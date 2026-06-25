package de.eisner.cinemaroomrestservicewithjava.controller;

import de.eisner.cinemaroomrestservicewithjava.dto.StatsResponse;
import de.eisner.cinemaroomrestservicewithjava.service.CinemaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ManagementController {

    private final CinemaService cinemaService;

    public ManagementController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    @GetMapping("/stats")
    public StatsResponse getStats(@RequestParam(required = false) String password) {
        return cinemaService.getStatistics(password);
    }
}
