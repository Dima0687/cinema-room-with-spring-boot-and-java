package de.eisner.cinemaroomrestservicewithjava.dto;

import de.eisner.cinemaroomrestservicewithjava.model.Seat;

public record ReturnResponse(
        Seat ticket
) {
}
