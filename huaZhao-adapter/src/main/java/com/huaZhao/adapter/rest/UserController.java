package com.huaZhao.adapter.rest;

import com.huaZhao.client.dto.UserDTO;
import com.huaZhao.client.request.UserCreateRequest;
import com.huaZhao.client.request.UserPageRequest;
import com.huaZhao.client.request.UserUpdateRequest;
import com.huaZhao.common.result.PageResult;
import com.huaZhao.common.result.R;
import com.huaZhao.application.service.UserApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Tag(name = "用户管理", description = "用户增删改查接口")
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserApplicationService userApplicationService;

    @PostMapping
    @Operation(summary = "创建用户")
    public R<UserDTO> create(@Valid @RequestBody UserCreateRequest request) {
        UserDTO user = userApplicationService.createUser(request);
        return R.ok(user);
    }

    @PutMapping
    @Operation(summary = "更新用户")
    public R<UserDTO> update(@Valid @RequestBody UserUpdateRequest request) {
        UserDTO user = userApplicationService.updateUser(request);
        return R.ok(user);
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询用户")
    public R<UserDTO> getById(@Parameter(description = "用户ID") @PathVariable Long id) {
        UserDTO user = userApplicationService.getUserById(id);
        return R.ok(user);
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询用户")
    public R<PageResult<UserDTO>> page(@Valid UserPageRequest request) {
        PageResult<UserDTO> pageResult = userApplicationService.getUserPage(request);
        return R.ok(pageResult);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除用户")
    public R<Void> delete(@Parameter(description = "用户ID") @PathVariable Long id) {
        userApplicationService.deleteUser(id);
        return R.ok();
    }
}