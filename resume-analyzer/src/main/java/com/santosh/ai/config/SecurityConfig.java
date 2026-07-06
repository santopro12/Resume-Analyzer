package com.santosh.ai.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

import com.santosh.ai.security.JwtFilter;

@Configuration
public class SecurityConfig {
	private final JwtFilter jwtFilter;

	public SecurityConfig(
	        JwtFilter jwtFilter) {

	    this.jwtFilter = jwtFilter;
	}

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth
            	    .requestMatchers(
            	        "/api/auth/**",
            	        "/api/resume/upload",
            	        "/api/resume/test-gemini",
            	        "/api/dashboard/**",
            	        "/",
            	        "/index.html",
            	        "/css/**",
            	        "/js/**",
            	        "/images/**",
            	    		"/api/payment/**")
            	    .permitAll()
            	    .anyRequest().authenticated()
            	)

            .addFilterBefore(
                    jwtFilter,
                    UsernamePasswordAuthenticationFilter.class);

        return http.build();
        
    }
}