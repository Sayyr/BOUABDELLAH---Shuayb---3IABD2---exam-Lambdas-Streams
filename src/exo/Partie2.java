package exo;

import models.Trip;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;

public class Partie2 {

    public Map<String, Long> countByCity(List<Trip> trips) {
        Function<Trip, String> byCity = Trip::city;
        return trips.stream().collect(Collectors.groupingBy(byCity, Collectors.counting()));
    }

    public Map<String, Double> revenueByDriver(List<Trip> trips) {
        Function<Trip, String> byDriver = Trip::driverId;
        ToDoubleFunction<Trip> price = Trip::price;
        return trips.stream().collect(Collectors.groupingBy(byDriver, Collectors.summingDouble(price)));
    }

    public Map<String, Double> avgDurationByCity(List<Trip> trips) {
        Function<Trip, String> byCity = Trip::city;
        ToDoubleFunction<Trip> duration = Trip::durationMin;
        return trips.stream().collect(Collectors.groupingBy(byCity, Collectors.averagingDouble(duration)));
    }
}
