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
            new AmplitudeCreditDTO("CRED_CONSO", "Crédit Consommation"),
            new AmplitudeCreditDTO("CRED_IMMO", "Crédit Immobilier"),
            new AmplitudeCreditDTO("CRED_AUTO", "Crédit Automobile"),
            new AmplitudeCreditDTO("CRED_TRESO", "Crédit Trésorerie"),
            new AmplitudeCreditDTO("CRED_SCOLAIRE", "Crédit Scolaire"),
            new AmplitudeCreditDTO("CRED_EQUIP", "Crédit Équipement")
    );

    /** Indices clients (employeurs) de test : indice → (raison sociale, secteur). */
    private static final Map<String, AmplitudeClientDTO> CLIENTS_TEST = Map.of(
            "EMP001", new AmplitudeClientDTO("EMP001", "SONATEL SA", "Télécommunications"),
            "EMP002", new AmplitudeClientDTO("EMP002", "CBAO GROUPE ATTIJARIWAFA BANK", "Banque"),
            "EMP003", new AmplitudeClientDTO("EMP003", "SENELEC", "Énergie"),
            "EMP004", new AmplitudeClientDTO("EMP004", "ETAT DU SENEGAL", "Administration publique"),
            "EMP005", new AmplitudeClientDTO("EMP005", "GROUPE SUNU", "Assurance")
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
