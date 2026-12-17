package fr.fms.SpringDistopiaMvc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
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

                // Pages publiques
                .requestMatchers(
                    "/",
                    "/login",
                    "/register",
                    "/error",
                    "/css/**",
                    "/js/**",
                    "/images/**",
                    "/favicon.ico"
                ).permitAll()

                // Consultation publique
                .requestMatchers(
                    HttpMethod.GET,
                    "/movies/**",
                    "/cinemas/**",
                    "/screenings/**",
                    "/cities/**"
                ).permitAll()

                // Administration
                .requestMatchers("/admin/**")
                    .hasRole("ADMIN")

                // Réservations
                .requestMatchers("/bookings/**")
                    .hasAnyRole("USER", "ADMIN")

                .requestMatchers(
                    HttpMethod.GET,
                    "/cities",
                    "/cities/**"
                ).permitAll()

                .requestMatchers("/bookings", "/bookings/**")
                .hasAnyRole("USER", "ADMIN")

                .anyRequest().authenticated()
            )

            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll()
            )

            .logout(logout -> logout
                .logoutSuccessUrl("/")
                .permitAll()
            );

        return http.build();
    }

}