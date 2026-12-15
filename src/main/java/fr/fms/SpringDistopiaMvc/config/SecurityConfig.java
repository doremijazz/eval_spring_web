package fr.fms.SpringDistopiaMvc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                // Pages accessibles à tous
                .requestMatchers(
                    "/",
                    "/index",
                    "/login",
                    "/register",
                    "/basket",
                    "/add",
                    "/remove",
                    "/css/**",
                    "/js/**",
                    "/images/**"
                ).permitAll()

                // Fonctionnalités réservées aux ADMIN
                .requestMatchers(
                    "/article",
                    "/save",
                    "/delete",
                    "/edit"
                ).hasRole("ADMIN")

                // Fonctionnalités nécessitant un compte
                .requestMatchers(
                    "/checkout",
                    "/order",
                    "/orders"
                ).hasAnyRole("USER", "ADMIN")

                .anyRequest().authenticated()
            )

            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/index", false)
                .failureUrl("/login?error")
                .permitAll()
            )

            .logout(logout -> logout
                .logoutSuccessUrl("/index")
                .permitAll()
            );

        return http.build();
    }

}