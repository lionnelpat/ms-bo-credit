package bank.cbao.ms_bo_credit.client;

import bank.cbao.ms_bo_credit.dto.external.AmplitudeClientDTO;
import bank.cbao.ms_bo_credit.dto.external.AmplitudeCreditDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Stub local du core banking Amplitude — renvoie un jeu de crédits de test.
 * Actif tant que {@code amplitude.stub-enabled} vaut true (valeur par défaut).
 * Remplacé par {@link AmplitudeRestClient} dès que l'endpoint réel est disponible.
 */
@Slf4j
@Component
@ConditionalOnProperty(name = "amplitude.stub-enabled", havingValue = "true", matchIfMissing = true)
public class AmplitudeClientStub implements AmplitudeClient {

    private static final List<AmplitudeCreditDTO> CREDITS_TEST = List.of(
            new AmplitudeCreditDTO("407", "Crédit Conso - court terme"),
            new AmplitudeCreditDTO("417", "Crédit Conso - moyen terme"),
            new AmplitudeCreditDTO("419", "Crédit Auto - court terme"),
            new AmplitudeCreditDTO("409", "Crédit Auto - moyen terme"),
            new AmplitudeCreditDTO("215", "Crédit Spécial"),
            new AmplitudeCreditDTO("516", "Crédit Am Sa Keur - moyen terme"),
            new AmplitudeCreditDTO("526", "Crédit Am Sa Keur - long terme"),
            new AmplitudeCreditDTO("443", "Crédit Acquisition Clé en Main - moyen terme"),
            new AmplitudeCreditDTO("423", "Crédit Acquisition Clé en Main - long terme")
    );

    /** Indices clients (employeurs) de test : indice → (raison sociale, secteur). */
    private static final Map<String, AmplitudeClientDTO> CLIENTS_TEST = Map.of(
            "0006829", new AmplitudeClientDTO("0006829", "LA SENEGALAISE DE L'AUTOMOBILE", "Automobile"),
            "0158428", new AmplitudeClientDTO("0158428", "MTOA (Imperial Tabacco)", "Tabac"),
            "0004509", new AmplitudeClientDTO("0004509", "SONATEL SA", "Télécoms"),
            "1037564", new AmplitudeClientDTO("1037564", "FREE (TIGO)", "Télécoms"),
            "0160635", new AmplitudeClientDTO("0160635", "VIVO ENERGY (SHELL)", "Énergie")
    );

    @Override
    public List<AmplitudeCreditDTO> fetchCredits() {
        log.info("Amplitude STUB — retour de {} crédits de test", CREDITS_TEST.size());
        return CREDITS_TEST;
    }

    @Override
    public Optional<AmplitudeClientDTO> verifierIndiceClient(String indice) {
        if (indice == null) {
            return Optional.empty();
        }
        String key = indice.toUpperCase().trim();
        AmplitudeClientDTO client = CLIENTS_TEST.get(key);
        log.info("Amplitude STUB — vérification indice client '{}' : {}", key,
                client != null ? "trouvé (" + client.raisonSociale() + ")" : "introuvable");
        return Optional.ofNullable(client);
    }
}
