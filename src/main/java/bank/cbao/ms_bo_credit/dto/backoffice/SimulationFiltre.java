package bank.cbao.ms_bo_credit.dto.backoffice;

import bank.cbao.ms_bo_credit.domain.enums.PeriodeSimulation;
import bank.cbao.ms_bo_credit.domain.enums.StatutSimulation;

import java.time.LocalDate;

/**
 * Critères de filtrage des simulations back-office (interne, non sérialisé).
 */
public record SimulationFiltre(
        String codePays,
        String produitCode,
        StatutSimulation statut,
        LocalDate dateDebut,
        LocalDate dateFin,
        Boolean alerteEndettement,
        String search,
        PeriodeSimulation periode,
        int page,
        int size
) {}
