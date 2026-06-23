package bank.cbao.ms_bo_credit.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration des notifications back-office, externalisée dans Consul KV.
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "notification")
public class NotificationProperties {

    /** Rôle destinataire des notifications de validation des conventions. */
    private String responsablePlateformeRole = "RESPONSABLE_PLATEFORME";

    /** Si true, un email est envoyé en plus de la notification interne (RG8). */
    private boolean emailEnabled = false;

    /** Adresse email du responsable plateforme (requise si emailEnabled). */
    private String responsablePlateformeEmail;

    /** URL de base du service de notification (ms-notification). */
    private String mailBaseUrl;

    /** Chemin de l'endpoint d'envoi d'email. */
    private String mailApiPath = "/api/v1/notifications/email";
}
