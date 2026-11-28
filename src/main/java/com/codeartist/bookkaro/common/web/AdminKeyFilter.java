package com.codeartist.bookkaro.common.web;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Order(2)
@Component
public class AdminKeyFilter extends OncePerRequestFilter {
    @Value("${bookkaro.admin.key}")
    private String providedKey;
    @Override
    public void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException{

        if(!request.getRequestURI().startsWith("/admin")){
            filterChain.doFilter(request,response);
            return;

        }
        String reqHeader = request.getHeader("X-Admin-Key");

        if(providedKey.equals(reqHeader)){
            filterChain.doFilter(request,response);
        }
        else{
            response.setStatus(401);// UnAuthorised
            response.getWriter().write("{\"status \": 401 , Admin key does not matches.");
            response.setContentType("applicataion/json");
        }

    }
}
