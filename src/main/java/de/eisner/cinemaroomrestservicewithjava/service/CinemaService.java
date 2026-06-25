package de.eisner.cinemaroomrestservicewithjava.service;

import de.eisner.cinemaroomrestservicewithjava.dto.*;
import de.eisner.cinemaroomrestservicewithjava.exception.CinemaException;
import de.eisner.cinemaroomrestservicewithjava.exception.PasswordException;
import de.eisner.cinemaroomrestservicewithjava.model.Cinema;
import de.eisner.cinemaroomrestservicewithjava.model.Seat;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CinemaService {
    private final Cinema cinema;
    private final Map<UUID, Seat> purchasedTickets = new ConcurrentHashMap<>();

    public CinemaService() {
        int rows = 9;
        int columns = 9;
        List<Seat> seats = new ArrayList<>();
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= columns; j++) {
                int price = (i < 5) ? 10 : 8;
                seats.add(new Seat(i, j, price));
            }
        }
        this.cinema = new Cinema(rows, columns, seats);
    }

    public Cinema getCinemaLayout() {
        return cinema;
    }

    public PurchaseResponse purchaseTicket(PurchaseRequest req) {
        if (req.row() < 1 || req.row() > 9 || req.column() < 1 || req.column() > 9) {
            throw new CinemaException("The number of a row or a column is out of bounds!");
        }

        synchronized (cinema.seats()) {
            Iterator<Seat> iterator = cinema.seats().iterator();
            while (iterator.hasNext()) {
                Seat seat = iterator.next();
                if (req.row() == seat.row() && req.column() == seat.column()) {
                    iterator.remove();
                    UUID token = UUID.randomUUID();
                    purchasedTickets.put(token, seat);
                    return new PurchaseResponse(token, seat);
                }
            }
        }
        throw new CinemaException("The ticket has been already purchased!");
    }

    public ReturnResponse returnTicket(ReturnRequest req) {
        Seat seat = purchasedTickets.remove(req.token());

        if (seat == null) {
            throw new CinemaException("Wrong token!");
        }

        synchronized (cinema.seats()) {
            cinema.seats().add(seat);
            cinema.seats().sort(Comparator.comparingInt(Seat::row)
                    .thenComparingInt(Seat::column));
        }

        return new ReturnResponse(seat);
    }

    public StatsResponse getStatistics(String password) {

        if (!"super_secret".equals(password)) {
            throw new PasswordException("The password is wrong!");
        }

        int currentIncome = purchasedTickets.values().stream().mapToInt(Seat::price).sum();
        int availableSeats = cinema.seats().size();
        int purchasedTicketsCount = purchasedTickets.size();

        return new StatsResponse(currentIncome, availableSeats, purchasedTicketsCount);
    }
}
