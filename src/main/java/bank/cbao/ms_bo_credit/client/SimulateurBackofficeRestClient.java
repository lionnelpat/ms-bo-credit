package bank.cbao.ms_bo_credit.client;

import bank.cbao.ms_bo_credit.config.SimulateurProperties;
import bank.cbao.ms_bo_credit.domain.enums.PeriodeSimulation;
import bank.cbao.ms_bo_credit.dto.backoffice.*;
import bank.cbao.ms_bo_credit.exception.ResourceNotFoundException;
import bank.cbao.ms_bo_credit.exception.SimulateurIndisponibleException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.util.UriBuilder;

import java.net.URI;
import java.util.function.Function;

/**
 * Client HTTP vers les API back-office du ms-simulateur-credit.
 */
@Slf4j
@Component
public class SimulateurBackofficeRestClient implements SimulateurBackofficeClient {

    private final RestClient restClient;
    private final String basePath;

    public SimulateurBackofficeRestClient(SimulateurProperties properties) {
        this.restClient = RestClient.builder().baseUrl(properties.getBaseUrl()).build();
        this.basePath = properties.getBackofficePath();
    }

    @Override
    public PageResponse<SimulationListItemDTO> rechercherSimulations(SimulationFiltre f) {
        return get(uri -> appliquerFiltre(uri.path(basePath + "/simulations"), f).build(),
                new ParameterizedTypeReference<>() {});
    }

    @Override
    public PageResponse<SimulationListItemDTO> listerLeads(SimulationFiltre f) {
        return get(uri -> appliquerFiltre(uri.path(basePath + "/leads"), f).build(),
                new ParameterizedTypeReference<>() {});
    }

    @Override
    public SimulationDetailDTO getSimulationDetail(Long id, String codePays) {
        return get(uri -> uri.path(basePath + "/simulations/{id}")
                        .queryParamIfPresent("codePays", java.util.Optional.ofNullable(codePays))
                        .build(id),
                new ParameterizedTypeReference<>() {});
    }

    @Override
    public StatsSimulationDTO getStats(String codePays) {
        return get(uri -> uri.path(basePath + "/simulations/stats")
                        .queryParamIfPresent("codePays", java.util.Optional.ofNullable(codePays))
                        .build(),
                new ParameterizedTypeReference<>() {});
    }

    @Override
    public DashboardStatsDTO getDashboardStats(String codePays, PeriodeSimulation periode) {
        return get(uri -> avecPaysPeriode(uri.path(basePath + "/dashboard/stats"), codePays, periode).build(),
                new ParameterizedTypeReference<>() {});
    }

    @Override
    public VolumetrieHebdomadaireDTO getVolumetrie(String codePays, PeriodeSimulation periode) {
        return get(uri -> avecPaysPeriode(uri.path(basePath + "/dashboard/volumetrie"), codePays, periode).build(),
                new ParameterizedTypeReference<>() {});
    }

    @Override
    public PerformanceZoneDTO getPerformanceZones(String codePays, PeriodeSimulation periode) {
        return get(uri -> avecPaysPeriode(uri.path(basePath + "/dashboard/performance-zones"), codePays, periode).build(),
                new ParameterizedTypeReference<>() {});
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    private <T> T get(Function<UriBuilder, URI> uriFn, ParameterizedTypeReference<T> type) {
        try {
            return restClient.get().uri(uriFn)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, (req, res) -> {
                        HttpStatusCode sc = res.getStatusCode();
                        if (sc.value() == 404) {
                            throw new ResourceNotFoundException("Ressource introuvable côté simulateur");
                        }
                        if (sc.is5xxServerError()) {
                            throw new SimulateurIndisponibleException(
                                    "Le simulateur a retourné une erreur " + sc.value());
                        }
                        throw new IllegalArgumentException(
                                "Requête invalide vers le simulateur (HTTP " + sc.value() + ")");
                    })
                    .body(type);
        } catch (RestClientException ex) {
            // erreur de transport (connexion refusée, timeout, DNS…)
            log.error("Échec de l'appel au back-office du simulateur", ex);
            throw new SimulateurIndisponibleException(
                    "Le service simulateur est injoignable : " + ex.getMessage());
        }
    }

    private UriBuilder appliquerFiltre(UriBuilder uri, SimulationFiltre f) {
        uri.queryParamIfPresent("codePays", java.util.Optional.ofNullable(f.codePays()))
           .queryParamIfPresent("produitCode", java.util.Optional.ofNullable(f.produitCode()))
           .queryParamIfPresent("statut", java.util.Optional.ofNullable(f.statut()))
           .queryParamIfPresent("dateDebut", java.util.Optional.ofNullable(f.dateDebut()))
           .queryParamIfPresent("dateFin", java.util.Optional.ofNullable(f.dateFin()))
           .queryParamIfPresent("alerteEndettement", java.util.Optional.ofNullable(f.alerteEndettement()))
           .queryParamIfPresent("search", java.util.Optional.ofNullable(f.search()))
           .queryParamIfPresent("periode", java.util.Optional.ofNullable(f.periode()))
           .queryParam("page", f.page())
           .queryParam("size", f.size());
        return uri;
    }

    private UriBuilder avecPaysPeriode(UriBuilder uri, String codePays, PeriodeSimulation periode) {
        return uri.queryParamIfPresent("codePays", java.util.Optional.ofNullable(codePays))
                  .queryParamIfPresent("periode", java.util.Optional.ofNullable(periode));
    }
}
