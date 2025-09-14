package org.example.bloglab.configs;

import org.example.bloglab.utils.JwtAutConverter;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final JwtAutConverter jwtAutConverter;

    public SecurityConfig(JwtAutConverter jwtAutConverter) {
        this.jwtAutConverter = jwtAutConverter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity, OAuth2ResourceServerProperties oAuth2ResourceServerProperties) throws Exception {
    httpSecurity
            .csrf(csrf->csrf.disable())
            .authorizeHttpRequests(authorize-> authorize
                    .requestMatchers("/api/v2/posts").authenticated()
                    .requestMatchers("/api/v2/post/**").authenticated()
                    .requestMatchers("/api/v2/newpost").hasRole("user")
                    .requestMatchers("/api/v2/updatepost").hasRole("user")
                    .requestMatchers("/api/v2/deletepost/**").hasAnyRole("user","admin")
                    .requestMatchers("/api/v2/count").hasRole("admin")
                    .anyRequest().authenticated()
            ).oauth2ResourceServer(ouath -> ouath.jwt(jwtConfigurer ->
                    jwtConfigurer.jwtAuthenticationConverter(jwtAutConverter)));
    return httpSecurity.build();
    }
}
