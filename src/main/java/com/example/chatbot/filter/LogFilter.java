package com.example.chatbot.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.util.UUID;

@Component
@Order(1)
@Slf4j
public class LogFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        long startTime = System.currentTimeMillis();

        try {
            MDC.put("requestId", UUID.randomUUID().toString());
            MDC.put("requestMethod", ((HttpServletRequest) request).getMethod());
            MDC.put("requestURI", ((HttpServletRequest) request).getRequestURI());

            log.info("Incoming request");

            filterChain.doFilter(request, response);

        } catch (Exception e) {
            log.error("Exception occurred: {}", e.getMessage());
        } finally {
            long duration = System.currentTimeMillis() - startTime;

            if (((HttpServletResponse) response).getStatus() >= 400) {
                log.info("Completed with error status {} in {} ms", ((HttpServletResponse) response).getStatus(), duration);
            } else log.info("Completed with status {} in {} ms", ((HttpServletResponse) response).getStatus(), duration);

            MDC.clear();
        }
    }
}