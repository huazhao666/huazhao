package com.huaZhao.infrastructure.config;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.context.annotation.Configuration;

/**
 * Dubbo 配置
 */
@Configuration
@EnableDubbo(scanBasePackages = "com.huaZhao.adapter.rpc")
public class DubboConfig {
}