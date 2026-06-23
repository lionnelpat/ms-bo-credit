package bank.cbao.ms_bo_credit.dto.response;

import java.util.List;

/**
 * Une zone et l'ensemble de ses agences (avec leur code).
 */
public record ZoneAvecAgencesDTO(
        String zone,
        int nbAgences,
        List<AgenceDTO> agences
) {}
