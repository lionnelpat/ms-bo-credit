package bank.cbao.ms_bo_credit.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Active la liaison des propriétés de configuration externalisées (Consul KV).
 */
@Configuration
@EnableConfigurationProperties({
        AmplitudeProperties.class,
        NotificationProperties.class,
        SimulateurProperties.class
})
public class AppConfig {
}
