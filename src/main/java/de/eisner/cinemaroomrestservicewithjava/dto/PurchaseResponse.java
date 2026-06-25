package de.eisner.cinemaroomrestservicewithjava.dto;


import de.eisner.cinemaroomrestservicewithjava.model.Seat;

import java.util.UUID;

public record PurchaseResponse(
        UUID token,
        Seat ticket
) {
}