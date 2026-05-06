package exo;

import models.Trip;

import java.time.LocalDate;
import java.util.List;
import java.util.function.Predicate;

public class Partie1 {

    public List<Trip> longAndExpensiveTrips(List<Trip> trips) {
        // distance > 10km et prix > 20€
        Predicate<Trip> isLongAndExpensive = t -> t.distanceKm() > 10 && t.price() > 20;
        return trips.stream().filter(isLongAndExpensive).toList();
    }

    public List<Trip> badTrips(List<Trip> trips) {
        // rating < 3
        Predicate<Trip> isBad = t -> t.rating() < 3;
        return trips.stream().filter(isBad).toList();
    }

    public List<Trip> recentTrips(List<Trip> trips) {
        // aujourd’hui ou hier
        LocalDate today = LocalDate.now();
        LocalDate yesterday = today.minusDays(1);
        Predicate<Trip> tripPredicate = t -> {
            LocalDate tripDate = t.startTime().toLocalDate();
            return tripDate.equals(today) || tripDate.equals(yesterday);
        };
        return trips.stream()
                .filter(tripPredicate)
                .toList();
    }
}
