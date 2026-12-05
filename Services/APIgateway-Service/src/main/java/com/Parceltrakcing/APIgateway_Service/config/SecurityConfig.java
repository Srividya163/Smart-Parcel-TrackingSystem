package com.Parceltrakcing.APIgateway_Service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.http.HttpMethod;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.Parceltrakcing.APIgateway_Service.filter.JwtAuthenticationFilter;
import com.Parceltrakcing.APIgateway_Service.util.JwtUtil;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;

@Configuration
@EnableWebFluxSecurity
@Slf4j
@RequiredArgsConstructor 
public class SecurityConfig {

private final JwtAuthenticationFilter jwtAuthenticationFilter;

@Bean
public SecurityWebFilterChain securityWebFilterChain(
        ServerHttpSecurity http) {

    log.info("Configuring API Gateway Spring Security");

    return http
            .csrf(csrf -> csrf.disable())
            .addFilterAt(
                    jwtAuthenticationFilter,
                    SecurityWebFiltersOrder.AUTHENTICATION
            )
            .authorizeExchange(exchange -> exchange
                    .pathMatchers(
                            HttpMethod.POST,
                            "/v2/registers",
                            "/v2/login"
                    ).permitAll()
                    .anyExchange().authenticated()
            )
            .httpBasic(basic -> basic.disable())
            .formLogin(form -> form.disable())
            .build();
}
}
