package com.pizzeria.pizzeria_whatsapp.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            @Value("${admin.api-key:}") String adminApiKey) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/whatsapp/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/menu/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/horarios/**").permitAll()
                        .requestMatchers("/api/**").authenticated()
                        .anyRequest().permitAll())
                .addFilterBefore(
                        new ApiKeyFilter(adminApiKey),
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    private static final class ApiKeyFilter extends OncePerRequestFilter {
        private final String adminApiKey;

        private ApiKeyFilter(String adminApiKey) {
            this.adminApiKey = adminApiKey;
        }

        @Override
        protected void doFilterInternal(
                HttpServletRequest request,
                HttpServletResponse response,
                FilterChain filterChain) throws ServletException, IOException {

            String path = request.getRequestURI();
            boolean publicPath = path.startsWith("/api/whatsapp/")
                    || (HttpMethod.GET.matches(request.getMethod())
                    && (path.startsWith("/api/menu")
                    || path.startsWith("/api/horarios")));

            if (!publicPath && path.startsWith("/api/")
                    && (adminApiKey == null || adminApiKey.isBlank())) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED,
                        "ADMIN_API_KEY no está configurada");
                return;
            }

            if (!publicPath && path.startsWith("/api/")) {
                String providedKey = request.getHeader("X-API-Key");
                if (providedKey == null || !adminApiKey.equals(providedKey)) {
                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED,
                            "X-API-Key inválida");
                    return;
                }

                var authentication = new UsernamePasswordAuthenticationToken(
                        "admin",
                        null,
                        List.of(new SimpleGrantedAuthority("ROLE_ADMIN")));
                SecurityContextHolder.getContext()
                        .setAuthentication(authentication);
            }

            filterChain.doFilter(request, response);
        }
    }
}
