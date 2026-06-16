package com.huaZhao.infrastructure.persistence;

import com.baomidou.mybatisplus.annotation.*;
import com.huaZhao.infrastructure.persistence.BasePO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * 用户持久化对象 - ORM 映射专用，与领域实体分离
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("t_user")
public class UserPO extends BasePO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String username;

    private String password;

    private String email;

    private String phone;

    private String avatar;

    private Integer status;

    @TableLogic
    private Integer deleted;
}