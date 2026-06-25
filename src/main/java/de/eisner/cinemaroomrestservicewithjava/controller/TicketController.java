package de.eisner.cinemaroomrestservicewithjava.controller;

import de.eisner.cinemaroomrestservicewithjava.dto.PurchaseRequest;
import de.eisner.cinemaroomrestservicewithjava.dto.PurchaseResponse;
import de.eisner.cinemaroomrestservicewithjava.dto.ReturnRequest;
import de.eisner.cinemaroomrestservicewithjava.dto.ReturnResponse;
import de.eisner.cinemaroomrestservicewithjava.service.CinemaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TicketController {

    private final CinemaService cinemaService;

    public TicketController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    @PostMapping("/purchase")
    public PurchaseResponse purchaseSeat(@RequestBody PurchaseRequest req) {
        return cinemaService.purchaseTicket(req);
    }

    @PostMapping("/return")
    public ReturnResponse returnTicket(@RequestBody ReturnRequest req) {
        return cinemaService.returnTicket(req);
    }
}
