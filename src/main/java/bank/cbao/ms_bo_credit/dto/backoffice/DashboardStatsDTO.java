package bank.cbao.ms_bo_credit.dto.backoffice;

import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.math.BigDecimal;

/**
 * KPIs principaux du tableau de bord. Clés en snake_case.
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record DashboardStatsDTO(
        String codePays,
        String periode,
        long totalSimulations,
        long totalLeads,
        double tauxConversionPct,
        BigDecimal montantCumule,
        BigDecimal montantMoyen,
        long simulationsEnAttente,
        Double evolutionSimulationsPct
) {}
