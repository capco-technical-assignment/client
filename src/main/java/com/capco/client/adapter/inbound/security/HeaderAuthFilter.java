package com.capco.client.adapter.inbound.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static com.capco.client.domain.constants.AppConstants.ROLE_PREFIX;

@Slf4j
public class HeaderAuthFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String username = request.getHeader("X-User-Id");
        String rolesHeader = request.getHeader("X-User-Roles");
        String clientTypeHeader = request.getHeader("X-User-Type");
        log.info("username {} roles {}", username, rolesHeader);
        log.info("clientType {}", clientTypeHeader);
        if (username != null) {
            List<SimpleGrantedAuthority> authorities = rolesHeader == null
                    ? List.of()
                    : Arrays.stream(rolesHeader.split(","))
                    .map(this::sanitizeRole)
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toCollection(ArrayList::new));
            authorities.add(new SimpleGrantedAuthority(clientTypeHeader));
            log.info("authorities: {}", Arrays.toString(authorities.toArray()));
            var authentication = new UsernamePasswordAuthenticationToken(username, null, authorities);
            SecurityContextHolder.getContext().setAuthentication(authentication);
        } else {
            SecurityContextHolder.clearContext();
        }
        filterChain.doFilter(request, response);
    }

    private String sanitizeRole(String role) {
        role = role.trim().toUpperCase();
        return role.startsWith(ROLE_PREFIX) ? role : ROLE_PREFIX + role;
    }
}
