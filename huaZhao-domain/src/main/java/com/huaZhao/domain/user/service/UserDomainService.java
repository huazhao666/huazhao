package com.huaZhao.domain.user.service;

import com.huaZhao.common.enums.ResultCode;
import com.huaZhao.common.exception.BusinessException;
import com.huaZhao.domain.user.entity.User;
import com.huaZhao.domain.user.repository.UserRepository;

import java.util.List;

/**
 * 用户领域服务 - 封装跨实体/跨聚合的业务规则
 */
public class UserDomainService {

    private final UserRepository userRepository;

    public UserDomainService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(User user) {
        userRepository.findByUsername(user.getUsername()).ifPresent(u -> {
            throw new BusinessException(ResultCode.USER_NAME_DUPLICATE);
        });
        user.activate();
        return userRepository.save(user);
    }

    public User updateUser(User user) {
        User existing = userRepository.findById(user.getId())
                .orElseThrow(() -> new BusinessException(ResultCode.USER_NOT_FOUND));
        if (user.getEmail() != null) {
            existing.changeEmail(user.getEmail());
        }
        if (user.getPhone() != null) {
            existing.changePhone(user.getPhone());
        }
        if (user.getStatus() != null) {
            if (user.getStatus() == 1) {
                existing.activate();
            } else {
                existing.disable();
            }
        }
        return userRepository.save(existing);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ResultCode.USER_NOT_FOUND));
    }

    public List<User> getUserPage(int pageNum, int pageSize, String username, String email, String phone, Integer status) {
        return userRepository.findPage(pageNum, pageSize, username, email, phone, status);
    }

    public long countUsers(String username, String email, String phone, Integer status) {
        return userRepository.count(username, email, phone, status);
    }

    public void deleteUser(Long id) {
        if (userRepository.findById(id).isEmpty()) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }
        boolean success = userRepository.deleteById(id);
        if (!success) {
            throw new BusinessException(ResultCode.OPERATION_FAILED, "删除用户失败");
        }
    }

    public boolean existsById(Long id) {
        return userRepository.findById(id).isPresent();
    }
}