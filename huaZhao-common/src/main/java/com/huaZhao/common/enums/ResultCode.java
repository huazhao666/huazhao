package com.huaZhao.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 统一返回码枚举
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    SUCCESS(200, "操作成功"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未授权"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "资源不存在"),
    METHOD_NOT_ALLOWED(405, "请求方法不支持"),
    CONFLICT(409, "数据冲突"),
    INTERNAL_ERROR(500, "服务器内部错误"),

    // 业务异常 1xxx
    USER_NOT_FOUND(1001, "用户不存在"),
    USER_NAME_DUPLICATE(1002, "用户名已存在"),
    PARAM_INVALID(1003, "参数校验失败"),
    DATA_NOT_EXIST(1004, "数据不存在"),
    OPERATION_FAILED(1005, "操作失败"),

    // 系统异常 2xxx
    DB_ERROR(2001, "数据库异常"),
    REDIS_ERROR(2002, "Redis异常"),
    KAFKA_ERROR(2003, "Kafka消息发送失败"),
    DUBBO_ERROR(2004, "Dubbo服务调用失败"),
    DISTRIBUTED_LOCK_ERROR(2005, "分布式锁获取失败"),
    ;

    private final int code;
    private final String message;
}