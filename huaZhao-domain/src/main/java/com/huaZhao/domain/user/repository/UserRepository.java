package com.huaZhao.domain.user.repository;

import com.huaZhao.domain.user.entity.User;

import java.util.List;
import java.util.Optional;

/**
 * 用户仓储接口 - 领域层定义契约，不依赖任何 ORM 框架
 */
public interface UserRepository {

    User save(User user);

    Optional<User> findById(Long id);

    Optional<User> findByUsername(String username);

    List<User> findPage(int pageNum, int pageSize, String username, String email, String phone, Integer status);

    long count(String username, String email, String phone, Integer status);

    boolean deleteById(Long id);
}