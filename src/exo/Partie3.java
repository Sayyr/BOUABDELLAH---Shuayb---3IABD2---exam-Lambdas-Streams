package exo;

import models.Trip;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Partie3 {

    public List<Trip> top10ExpensiveTrips(List<Trip> trips) {
        Comparator<Trip> byPriceDesc = Comparator.comparingDouble(Trip::price).reversed();
        return trips.stream().sorted(byPriceDesc).limit(10).toList();
    }

    public Optional<Trip> bestTrip(List<Trip> trips) {
        Comparator<Trip> byRating = Comparator.comparingDouble(Trip::rating);
        return trips.stream().max(byRating);
    }
}
