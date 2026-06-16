package com.huaZhao.adapter.rpc;

import com.huaZhao.client.dto.UserDTO;
import com.huaZhao.client.service.UserRpcService;
import com.huaZhao.application.service.UserApplicationService;
import org.apache.dubbo.config.annotation.DubboService;

@DubboService(version = "1.0.0", timeout = 3000, retries = 0)
public class UserRpcServiceImpl implements UserRpcService {

    private final UserApplicationService userApplicationService;

    public UserRpcServiceImpl(UserApplicationService userApplicationService) {
        this.userApplicationService = userApplicationService;
    }

    @Override
    public UserDTO getUserById(Long userId) {
        return userApplicationService.getUserById(userId);
    }

    @Override
    public boolean existsById(Long userId) {
        return userApplicationService.getUserById(userId) != null;
    }
}