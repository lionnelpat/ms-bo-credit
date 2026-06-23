package bank.cbao.ms_bo_credit.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration d'accès aux API back-office du ms-simulateur-credit.
 * Externalisée dans Consul KV, rechargeable à chaud.
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "simulateur")
public class SimulateurProperties {

    /** URL de base du ms-simulateur-credit. */
    private String baseUrl = "http://ms-simulateur-credit:8081";

    /** Préfixe des endpoints back-office du simulateur. */
    private String backofficePath = "/api/v1/backoffice";
}
