package exo;

import models.Trip;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;

public class Partie4 {

    public double totalRevenueSequential(List<Trip> trips) {
        ToDoubleFunction<Trip> price = Trip::price;
        return trips.stream().mapToDouble(price).sum();
    }

    public double totalRevenueParallel(List<Trip> trips) {
        ToDoubleFunction<Trip> price = Trip::price;
        return trips.parallelStream().mapToDouble(price).sum();
    }

    public Map<String, Long> countByCityParallel(List<Trip> trips) {
        Function<Trip, String> byCity = Trip::city;
        return trips.parallelStream().collect(Collectors.groupingByConcurrent(byCity, Collectors.counting()));
    }

    public List<Trip> premiumTripsParallel(List<Trip> trips) {
        Predicate<Trip> isPremium = t -> t.price() > 30 && t.rating() > 4;
        return trips.parallelStream().filter(isPremium).toList();
    }
}
