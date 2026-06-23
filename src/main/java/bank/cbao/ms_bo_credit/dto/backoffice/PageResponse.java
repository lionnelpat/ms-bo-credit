package bank.cbao.ms_bo_credit.dto.backoffice;

import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.util.List;

/**
 * Réponse paginée renvoyée par le simulateur (format Spring Page, snake_case).
 * Les champs {@code pageable}/{@code sort} du simulateur sont ignorés ici ;
 * seuls les éléments utiles à la pagination front sont conservés.
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record PageResponse<T>(
        List<T> content,
        int number,
        int size,
        long totalElements,
        int totalPages,
        boolean first,
        boolean last,
        int numberOfElements
) {}
