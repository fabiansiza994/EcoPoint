package com.ecopoint.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class ApiKeyFilter extends OncePerRequestFilter {
    private final EcoPointProperties ecoPointProperties;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String uri = request.getRequestURI();

        if (uri.startsWith("/api")) {

            String apiKey = request.getHeader("X-API-KEY");

            if (apiKey == null || !apiKey.equals(ecoPointProperties.getSecurity().getApiKey())) {
                log.error("API key invalida para uri={} metodo={} origen={}",
                        uri, request.getMethod(), request.getRemoteAddr());

                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.getWriter().write("{\"message\":\"Invalid API Key\"}");
                return;
            }

            log.info("API key validada para uri={} metodo={}", uri, request.getMethod());
        }
        filterChain.doFilter(request, response);
    }
}
