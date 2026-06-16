package com.example.financial.control.core.service;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {
    private static final Logger log = LoggerFactory.getLogger(JwtFilter.class);
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");

        if(authHeader==null || !authHeader.startsWith("Bearer ")){
            log.warn("JWT skip: Authorization header missing or no 'Bearer ' prefix. header=[{}]", authHeader);
            filterChain.doFilter(request,response);
            return;
        }

        String token = authHeader.substring(7);
        try {
            String userId = jwtService.extractUserId(token);
            log.warn("JWT extracted userId=[{}]", userId);
            if(userId!= null && SecurityContextHolder.getContext().getAuthentication()==null){

                UserDetails user = userDetailsService.loadUserByUsername(userId);
                log.warn("JWT loaded user=[{}]", user.getUsername());

                if(jwtService.isTokenValid(token,user)){
                    log.warn("JWT valid -> authenticating");

                    UsernamePasswordAuthenticationToken auth =
                            new UsernamePasswordAuthenticationToken(
                                    user,null,user.getAuthorities()
                            );

                    auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    SecurityContextHolder.getContext().setAuthentication(auth);
                } else {
                    log.warn("JWT invalid: subject!=username or expired");
                }
            }
        } catch (Exception e) {
            log.warn("JWT auth failed: {}", e.toString());
            SecurityContextHolder.clearContext();
        }
        filterChain.doFilter(request,response);
    }
}
