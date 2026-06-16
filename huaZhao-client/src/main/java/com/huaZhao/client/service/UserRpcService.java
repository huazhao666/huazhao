package com.huaZhao.client.service;

import com.huaZhao.client.dto.UserDTO;

/**
 * 用户 RPC 服务接口 - Dubbo 服务提供者和消费者共享
 */
public interface UserRpcService {

    /**
     * 根据ID获取用户信息
     *
     * @param userId 用户ID
     * @return 用户DTO
     */
    UserDTO getUserById(Long userId);

    /**
     * 校验用户是否存在
     *
     * @param userId 用户ID
     * @return true-存在 false-不存在
     */
    boolean existsById(Long userId);
}