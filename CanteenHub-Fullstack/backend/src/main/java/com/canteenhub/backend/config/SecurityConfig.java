package com.canteenhub.backend.config;

import com.canteenhub.backend.security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Value("${app.cors.allowed-origins}")
    private String allowedOrigins;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // Public endpoints
                        .requestMatchers("/api/auth/signup", "/api/auth/login").permitAll()
                        .requestMatchers("/api/staff/login").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/vendors/**", "/api/items/**", "/api/cuisines/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/vendors/*/items").hasAnyAuthority("ROLE_ADMIN", "ROLE_CANTEEN")
                        .requestMatchers(HttpMethod.PUT, "/api/items/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_CANTEEN")
                        .requestMatchers(HttpMethod.DELETE, "/api/items/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_CANTEEN")
                        .requestMatchers("/api/complaints/track/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/complaints").permitAll()
                        .requestMatchers("/api/reviews/vendor/**", "/api/reviews/item/**").permitAll()
                        .requestMatchers("/actuator/**").permitAll()
                        // Staff/admin protected
                        .requestMatchers("/api/employees/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_CANTEEN")
                        .requestMatchers("/api/complaints/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_CANTEEN")
                        .requestMatchers("/api/orders/vendor/**", "/api/orders/admin/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_CANTEEN")
                        .requestMatchers(HttpMethod.PATCH, "/api/orders/*/status").hasAnyAuthority("ROLE_ADMIN", "ROLE_CANTEEN")
                        // Inventory management & analytics dashboard - staff only
                        .requestMatchers("/api/inventory/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_CANTEEN")
                        .requestMatchers("/api/analytics/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_CANTEEN")
                        // Payment gateway - any authenticated customer
                        .requestMatchers("/api/payments/**").hasAnyAuthority("ROLE_USER", "ROLE_ADMIN", "ROLE_CANTEEN")
                        // Everything else requires a valid JWT
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of(allowedOrigins.split(",")));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
