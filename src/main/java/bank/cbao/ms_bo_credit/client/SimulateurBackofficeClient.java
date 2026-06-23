package bank.cbao.ms_bo_credit.client;

import bank.cbao.ms_bo_credit.domain.enums.PeriodeSimulation;
import bank.cbao.ms_bo_credit.dto.backoffice.*;

/**
 * Port d'accès aux API back-office du ms-simulateur-credit.
 * Deux implémentations sélectionnées par {@code simulateur.stub-enabled}.
 */
public interface SimulateurBackofficeClient {

    PageResponse<SimulationListItemDTO> rechercherSimulations(SimulationFiltre filtre);

    PageResponse<SimulationListItemDTO> listerLeads(SimulationFiltre filtre);

    SimulationDetailDTO getSimulationDetail(Long id, String codePays);

    StatsSimulationDTO getStats(String codePays);

    DashboardStatsDTO getDashboardStats(String codePays, PeriodeSimulation periode);

    VolumetrieHebdomadaireDTO getVolumetrie(String codePays, PeriodeSimulation periode);

    PerformanceZoneDTO getPerformanceZones(String codePays, PeriodeSimulation periode);
}
