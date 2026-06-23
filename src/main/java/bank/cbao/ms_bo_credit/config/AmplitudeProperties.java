package bank.cbao.ms_bo_credit.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration d'accès au core banking Amplitude.
 * Externalisée dans Consul KV (clé {@code amplitude.*}), rechargeable à chaud.
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "amplitude")
public class AmplitudeProperties {

    /**
     * Si true, utilise le stub local (données de test) au lieu du vrai core banking.
     * Activé par défaut tant que l'endpoint Amplitude réel n'est pas disponible.
     */
    private boolean stubEnabled = true;

    /** URL de base du core banking Amplitude (ex: http://amplitude-core:8080). */
    private String baseUrl;

    /** Chemin de l'endpoint listant les crédits. */
    private String creditsPath = "/api/v1/credits";

    /** Chemin de l'endpoint de vérification d'un indice client ({indice} sera substitué). */
    private String clientsPath = "/api/v1/clients/{indice}";
}
