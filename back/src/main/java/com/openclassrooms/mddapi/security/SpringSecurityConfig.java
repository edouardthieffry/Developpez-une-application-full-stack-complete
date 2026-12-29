package com.openclassrooms.mddapi.security;

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import java.nio.charset.StandardCharsets;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.web.SecurityFilterChain;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;

@Configuration
@EnableWebSecurity
@SecurityScheme(name = "bearerAuth", type = SecuritySchemeType.HTTP, scheme = "bearer", bearerFormat = "JWT")
public class SpringSecurityConfig {

  @Value("${oc.app.jwtSecret}")
  private String jwtKey;

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http, ApiSecurityErrorHandler apiSecurityErrorHandler) throws Exception{
    http.csrf(csrf -> csrf.disable())
      .authorizeHttpRequests(auth -> auth
      .requestMatchers(
        "/api/auth/register",
        "/api/auth/login",
        "/api/docs",
        "/api/swagger-ui/**",
        "/swagger-ui/**",
        "/v3/api-docs/**"
      ).permitAll()
      .anyRequest().authenticated()
      )
      .exceptionHandling(errors -> errors
        .authenticationEntryPoint(apiSecurityErrorHandler)
        .accessDeniedHandler(apiSecurityErrorHandler)
      )
      .oauth2ResourceServer(oauth2 -> oauth2
        .jwt(jwt -> {})
        .authenticationEntryPoint(apiSecurityErrorHandler)
        .accessDeniedHandler(apiSecurityErrorHandler)
      );
    return http.build();
  }

  @Bean
  public PasswordEncoder passwordEncoder(){
    return new BCryptPasswordEncoder();
  }
  @Bean
  public JwtEncoder jwtEncoder(){
    return new NimbusJwtEncoder(new ImmutableSecret<>(this.jwtKey.getBytes(StandardCharsets.UTF_8)));
  }

  @Bean
  public JwtDecoder jwtDecoder(){
    SecretKeySpec secretKey = new SecretKeySpec(jwtKey.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
    return NimbusJwtDecoder.withSecretKey(secretKey).macAlgorithm(MacAlgorithm.HS256).build();
  }
}
