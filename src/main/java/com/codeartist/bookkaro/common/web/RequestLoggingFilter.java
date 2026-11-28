package com.codeartist.bookkaro.common.web;

import io.lettuce.core.dynamic.annotation.CommandNaming;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;
@Component
@Order(1)
public class RequestLoggingFilter extends OncePerRequestFilter {
    Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);
    @Override
    public void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
    throws ServletException, IOException {
        String requestId  = request.getHeader("X-Request-Id");
        if(requestId== null || requestId.isBlank()) {
            requestId = UUID.randomUUID().toString();
        }
        MDC.put("requestId", requestId);
        response.setHeader("X-Request-Id", requestId);

        long startTime = System.currentTimeMillis();
        try{
            filterChain.doFilter(request,response);

        }finally {
            long endTime = System.currentTimeMillis();
            log.info("{} {} ->{} ({}ms)", request.getMethod(),request.getRequestURI(),
                    response.getStatus(),endTime-startTime);
        }
    }

}
