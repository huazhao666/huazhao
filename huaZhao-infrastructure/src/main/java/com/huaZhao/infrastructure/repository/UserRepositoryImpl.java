package com.huaZhao.infrastructure.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huaZhao.domain.user.entity.User;
import com.huaZhao.domain.user.repository.UserRepository;
import com.huaZhao.infrastructure.repository.mapper.UserMapper;
import com.huaZhao.infrastructure.persistence.UserPO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final UserMapper userMapper;

    @Override
    public User save(User user) {
        UserPO po = toPO(user);
        if (po.getId() == null) {
            userMapper.insert(po);
        } else {
            userMapper.updateById(po);
        }
        user.setId(po.getId());
        return user;
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(userMapper.selectById(id)).map(this::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        LambdaQueryWrapper<UserPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserPO::getUsername, username);
        return Optional.ofNullable(userMapper.selectOne(wrapper)).map(this::toDomain);
    }

    @Override
    public List<User> findPage(int pageNum, int pageSize, String username, String email, String phone, Integer status) {
        LambdaQueryWrapper<UserPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(username != null, UserPO::getUsername, username)
                .eq(email != null, UserPO::getEmail, email)
                .eq(phone != null, UserPO::getPhone, phone)
                .eq(status != null, UserPO::getStatus, status)
                .orderByDesc(UserPO::getCreateTime);
        Page<UserPO> page = new Page<>(pageNum, pageSize);
        Page<UserPO> result = userMapper.selectPage(page, wrapper);
        return result.getRecords().stream().map(this::toDomain).collect(Collectors.toList());
    }

    @Override
    public long count(String username, String email, String phone, Integer status) {
        LambdaQueryWrapper<UserPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(username != null, UserPO::getUsername, username)
                .eq(email != null, UserPO::getEmail, email)
                .eq(phone != null, UserPO::getPhone, phone)
                .eq(status != null, UserPO::getStatus, status);
        return userMapper.selectCount(wrapper);
    }

    @Override
    public boolean deleteById(Long id) {
        return userMapper.deleteById(id) > 0;
    }

    // ========== PO ⟷ Entity 转换 ==========

    private User toDomain(UserPO po) {
        if (po == null) return null;
        User user = new User();
        user.setId(po.getId());
        user.setUsername(po.getUsername());
        user.setPassword(po.getPassword());
        user.setEmail(po.getEmail());
        user.setPhone(po.getPhone());
        user.setAvatar(po.getAvatar());
        user.setStatus(po.getStatus());
        user.setCreateTime(po.getCreateTime());
        user.setUpdateTime(po.getUpdateTime());
        user.setCreateBy(po.getCreateBy());
        user.setUpdateBy(po.getUpdateBy());
        return user;
    }

    private UserPO toPO(User user) {
        if (user == null) return null;
        UserPO po = new UserPO();
        po.setId(user.getId());
        po.setUsername(user.getUsername());
        po.setPassword(user.getPassword());
        po.setEmail(user.getEmail());
        po.setPhone(user.getPhone());
        po.setAvatar(user.getAvatar());
        po.setStatus(user.getStatus());
        return po;
    }
}