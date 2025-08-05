package com.data.project.security.config;

import com.data.project.security.jwt.JWTAuthFilter;
import com.data.project.service.UserDetailServiceImp;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    @Autowired
    private JWTAuthFilter jwtAuthFilter;

    @Autowired
    private UserDetailServiceImp userDetailService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/register", "/api/auth/login", "/api/auth/me").permitAll()
                        .requestMatchers("/api/users/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/students").hasAnyRole("ADMIN", "MENTOR")
                        .requestMatchers(HttpMethod.GET, "/api/students/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/students").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/students/**").hasAnyRole("ADMIN", "STUDENT")
                        .requestMatchers(HttpMethod.GET, "/api/mentors").hasAnyRole("ADMIN", "STUDENT")
                        .requestMatchers(HttpMethod.GET, "/api/mentors/**").hasAnyRole("ADMIN", "MENTOR")
                        .requestMatchers(HttpMethod.POST, "/api/mentors").hasAnyRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/mentors/**").hasAnyRole("ADMIN", "MENTOR")
                        .requestMatchers(HttpMethod.GET, "/api/internship-phases/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/internship-phases").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/internship-phases/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/internship-phases/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/evaluation-criteria/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/evaluation-criteria").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/evaluation-criteria/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/evaluation-criteria/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/assessment-rounds/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/assessment-rounds").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/assessment-rounds/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/assessment-rounds/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/round-criteria/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/round-criteria").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/round-criteria/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/round-criteria/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/internship-assignments/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/internship-phases").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/internship-phases/*/status").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/assessment-results").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/assessment-results").hasRole("MENTOR")
                        .requestMatchers(HttpMethod.PUT, "/api/assessment-results/**").hasRole("MENTOR")
                        .anyRequest().authenticated()
                )
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}