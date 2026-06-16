package com.huaZhao.application.service;

import com.huaZhao.client.dto.UserDTO;
import com.huaZhao.client.request.UserCreateRequest;
import com.huaZhao.client.request.UserPageRequest;
import com.huaZhao.client.request.UserUpdateRequest;
import com.huaZhao.common.result.PageResult;
import com.huaZhao.domain.user.entity.User;
import com.huaZhao.domain.user.event.UserEventPublisher;
import com.huaZhao.domain.user.service.UserDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户应用服务 - 编排领域服务，管理事务边界，发布事件
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserApplicationService {

    private final UserDomainService userDomainService;
    private final UserEventPublisher userEventPublisher;

    @Transactional(rollbackFor = Exception.class)
    public UserDTO createUser(UserCreateRequest request) {
        User user = new User();
        BeanUtils.copyProperties(request, user);
        User savedUser = userDomainService.register(user);
        UserDTO dto = toDTO(savedUser);
        userEventPublisher.publishUserCreated(dto);
        log.info("[UserApp] 创建用户成功 userId={} username={}", savedUser.getId(), savedUser.getUsername());
        return dto;
    }

    @Transactional(rollbackFor = Exception.class)
    public UserDTO updateUser(UserUpdateRequest request) {
        User user = new User();
        user.setId(request.getId());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setStatus(request.getStatus());
        User updatedUser = userDomainService.updateUser(user);
        UserDTO dto = toDTO(updatedUser);
        userEventPublisher.publishUserUpdated(dto);
        log.info("[UserApp] 更新用户成功 userId={}", updatedUser.getId());
        return dto;
    }

    public UserDTO getUserById(Long id) {
        User user = userDomainService.getUserById(id);
        return toDTO(user);
    }

    public PageResult<UserDTO> getUserPage(UserPageRequest request) {
        List<User> users = userDomainService.getUserPage(
                (int) request.getCurrent(), (int) request.getSize(),
                request.getUsername(), request.getEmail(), request.getPhone(), request.getStatus());
        long total = userDomainService.countUsers(
                request.getUsername(), request.getEmail(), request.getPhone(), request.getStatus());
        List<UserDTO> dtoList = users.stream().map(this::toDTO).collect(Collectors.toList());
        long pages = total == 0 ? 0 : (total + request.getSize() - 1) / request.getSize();
        return new PageResult<>(request.getCurrent(), request.getSize(), total, pages, dtoList);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteUser(Long id) {
        userDomainService.deleteUser(id);
        userEventPublisher.publishUserDeleted(id);
        log.info("[UserApp] 删除用户成功 userId={}", id);
    }

    private UserDTO toDTO(User user) {
        if (user == null) return null;
        UserDTO dto = new UserDTO();
        BeanUtils.copyProperties(user, dto);
        return dto;
    }
}