package com.huaZhao.bootstrap.config;

import com.huaZhao.adapter.interceptor.AuthInterceptor;
import com.huaZhao.adapter.interceptor.LogInterceptor;
import com.huaZhao.adapter.interceptor.TraceIdInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new TraceIdInterceptor())
                .addPathPatterns("/**")
                .order(1);

        registry.addInterceptor(new LogInterceptor())
                .addPathPatterns("/**")
                .order(2);

        registry.addInterceptor(new AuthInterceptor())
                .addPathPatterns("/**")
                .order(3);
    }
}