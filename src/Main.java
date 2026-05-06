import exo.Partie1;
import exo.Partie2;
import exo.Partie3;
import exo.Partie4;
import factory.TripFactory;
import models.Trip;

void main() {
    List<Trip> trips = TripFactory.generateTrips(10);
    System.out.println("=== Trips générés ===");
    trips.forEach(System.out::println);
    System.out.println("=== Trips générés ===\n");

    System.out.println("=== Partie 1 ===");
    Partie1 p1 = new Partie1();
    List<Trip> longAndExpensive = p1.longAndExpensiveTrips(trips);
    List<Trip> bad = p1.badTrips(trips);
    List<Trip> recent = p1.recentTrips(trips);

    System.out.println("longAndExpensiveTrips: " + longAndExpensive.size());
    System.out.println("badTrips : " + bad.size());
    System.out.println("recentTrips : " + recent.size()+ "\n");

    System.out.println("=== Partie 2 ===");
    Partie2 p2 = new Partie2();
    Map<String, Double> avgDuration = p2.avgDurationByCity(trips);
    Map<String, Long> count = p2.countByCity(trips);
    Map<String, Double> revenue = p2.revenueByDriver(trips);

    System.out.println("countByCity: " + count);
    System.out.println("revenueByDriver : " + revenue);
    System.out.println("avgDurationByCity : " + avgDuration+ "\n");

    System.out.println("=== Partie 3 ===");
    Partie3 p3 = new Partie3();

    List<Trip> top10 = p3.top10ExpensiveTrips(trips);
    Optional<Trip> best = p3.bestTrip(trips);

    System.out.println("Top 10 expensive : " + top10.size());
    System.out.println("Best trip : " + best+ "\n");

    System.out.println("=== Partie 4 ===");
    Partie4 p4 = new Partie4();

    double revenueSeq = p4.totalRevenueSequential(trips);
    double revenuePar = p4.totalRevenueParallel(trips);
    Map<String, Long> countParallel = p4.countByCityParallel(trips);
    List<Trip> premium = p4.premiumTripsParallel(trips);

    System.out.println("Revenue séquentiel : " + revenueSeq);
    System.out.println("Revenue parallèle : " + revenuePar);
    System.out.println("Count by city parallel : " + countParallel);
    System.out.println("Premium trips : " + premium.size());
}
    // appeler les méthodes des exos icid
    // pour tester si ça marche bien, générer une liste de 10 éléments et afficher le résultat
