package de.eisner.cinemaroomrestservicewithjava.dto;

import java.util.UUID;

public record ReturnRequest(
        UUID token
) {
}