package de.eisner.cinemaroomrestservicewithjava.dto;

public record StatsResponse(
        int income,
        int available,
        int purchased
) {
}
