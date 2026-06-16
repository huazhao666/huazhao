package com.huaZhao.domain.user.event;

import com.huaZhao.client.dto.UserDTO;

/**
 * 用户事件发布接口 - 领域层只定义契约，实现在基础设施层
 */
public interface UserEventPublisher {

    void publishUserCreated(UserDTO user);

    void publishUserUpdated(UserDTO user);

    void publishUserDeleted(Long userId);
}