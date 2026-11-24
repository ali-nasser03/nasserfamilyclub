package com.team.football_manager.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Pages (.html and "/") must be checked with the server every time, so phones never show an
 * old copy after an update. Unchanged pages still load fast (the server answers "not modified").
 */
public class NoCacheForPagesInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        response.setHeader("Cache-Control", "no-cache");
        return true;
    }
}
