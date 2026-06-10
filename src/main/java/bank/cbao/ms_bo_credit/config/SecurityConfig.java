package bank.cbao.ms_bo_credit.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

/**
 * Configuration Spring Security du back-office crédit.
 *
 * <p>CORS : origines autorisées lues depuis {@code cors.allowed-origins}
 * (application.yaml en fallback, Consul KV en dev/prod), rechargeables à chaud.</p>
 *
 * <p>Itération 1 : endpoints CRUD ouverts (pas d'authentification) afin de
 * permettre les tests sans Keycloak. L'auditing renseigne alors "system".</p>
 *
 * <p>Itération 2 : réactiver l'authentification JWT Keycloak en décommentant
 * le bloc {@code oauth2ResourceServer} ci-dessous.</p>
 */
@Slf4j
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableConfigurationProperties(CorsProperties.class)
public class SecurityConfig {

    private final CorsProperties corsProperties;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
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

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        List<String> origins = corsProperties.getAllowedOrigins();

        if (origins.isEmpty()) {
            log.warn("Aucune origine CORS configurée — les appels cross-origin seront bloqués");
        } else {
            log.info("CORS — origines autorisées : {}", origins);
        }

        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(origins);
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("Authorization", "Content-Type", "Accept", "X-Requested-With"));
        config.setExposedHeaders(List.of("Content-Disposition"));
        config.setAllowCredentials(true);
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", config);
        return source;
    }
}
