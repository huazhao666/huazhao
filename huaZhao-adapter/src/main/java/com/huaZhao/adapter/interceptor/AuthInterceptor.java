package com.huaZhao.adapter.interceptor;

import com.alibaba.fastjson2.JSON;
import com.huaZhao.common.enums.ResultCode;
import com.huaZhao.common.result.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;

@Slf4j
public class AuthInterceptor implements HandlerInterceptor {

    private static final String[] WHITE_LIST = {
            "/health", "/swagger", "/v3/api-docs", "/doc.html", "/webjars", "/user/login"
    };

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();

        for (String white : WHITE_LIST) {
            if (uri.contains(white)) {
                return true;
            }
        }

        String token = request.getHeader("Authorization");
        if (token == null || token.isEmpty()) {
            log.warn("[Auth] 缺少Token uri={}", uri);
            writeUnauthorized(response, "缺少认证Token");
            return false;
        }

        if (!token.startsWith("Bearer ")) {
            log.warn("[Auth] Token格式错误 uri={}", uri);
            writeUnauthorized(response, "Token格式错误");
            return false;
        }

        String tokenValue = token.substring(7);
        if (!validateToken(tokenValue)) {
            log.warn("[Auth] Token无效或已过期 uri={}", uri);
            writeUnauthorized(response, "Token无效或已过期");
            return false;
        }

        return true;
    }

    private boolean validateToken(String token) {
        return token.length() > 0;
    }

    private void writeUnauthorized(HttpServletResponse response, String message) throws Exception {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        R<Void> result = R.fail(ResultCode.UNAUTHORIZED, message);
        response.getWriter().write(JSON.toJSONString(result));
    }
}