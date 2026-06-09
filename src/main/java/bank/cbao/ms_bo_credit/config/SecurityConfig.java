package bank.cbao.ms_bo_credit.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuration Spring Security du back-office crédit.
 *
 * <p>Itération 1 : endpoints CRUD ouverts (pas d'authentification) afin de
 * permettre les tests sans Keycloak. L'auditing renseigne alors "system".</p>
 *
 * <p>Itération 2 : réactiver l'authentification JWT Keycloak en décommentant
 * le bloc {@code oauth2ResourceServer} ci-dessous (nécessite un issuer-uri
 * joignable, configuré via Consul).</p>
 */
@Slf4j
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/actuator/**").permitAll()
                        // ── Itération 1 : CRUD ouvert (à restreindre en itération 2) ──
                        .requestMatchers("/api/v1/**").permitAll()
                        .anyRequest().authenticated()
                );

        /*
         * TODO Itération 2 — Réactiver l'authentification JWT Keycloak :
         *
         * .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> {}));
         *
         * Prérequis : spring.security.oauth2.resourceserver.jwt.issuer-uri
         * résolu via Consul vers un Keycloak joignable.
         */

        return http.build();
    }
}
