package com.huaZhao.client.request;

import lombok.Data;

import java.io.Serializable;

@Data
public class UserPageRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private long current = 1;
    private long size = 10;
    private String username;
    private String email;
    private String phone;
    private Integer status;
}