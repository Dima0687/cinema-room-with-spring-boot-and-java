package de.eisner.cinemaroomrestservicewithjava.controller;

import de.eisner.cinemaroomrestservicewithjava.model.Cinema;
import de.eisner.cinemaroomrestservicewithjava.service.CinemaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CinemaController {

    private final CinemaService cinemaService;

    public CinemaController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    @GetMapping("/seats")
    public Cinema getSeats() {
        return cinemaService.getCinemaLayout();
    }

}
