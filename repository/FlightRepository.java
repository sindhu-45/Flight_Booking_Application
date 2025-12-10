package flightbooking.flightbooking.repository;

import org.springframework.data.repository.CrudRepository;
import flightbooking.flightbooking.entity.*;


public interface FlightRepository extends CrudRepository<Flight, String> {
  public Iterable<Flight> findAllBySourceAndDestinationAndDate(
    String source,
    String destination,
    String date
  );
}
