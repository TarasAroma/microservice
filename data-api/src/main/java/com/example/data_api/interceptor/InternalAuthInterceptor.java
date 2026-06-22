package com.example.data_api.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
@Component
public class InternalAuthInterceptor implements HandlerInterceptor {
    @Value("${internal.secret}")
    private String internalSecret;

    private static final String HEADER_NAME= "X-INTERNAL-SECRET";

    @Override
    public boolean preHandle(HttpServletRequest request,HttpServletResponse response, Object handler){

        String headerValue = request.getHeader(HEADER_NAME);

        if(headerValue == null || !headerValue.equals(internalSecret)){
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            return false;
        }
        return true;
    }
}
