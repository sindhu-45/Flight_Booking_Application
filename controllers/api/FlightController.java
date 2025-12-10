package flightbooking.flightbooking.controllers.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
//import trainbookingapp.trainbookingapp.Response;
// import trainbookingapp.trainbookingapp.repository.TrainRepository;
// import trainbookingapp.trainbookingapp.entity.Train;

import flightbooking.flightbooking.Response;

import flightbooking.flightbooking.entity.*;

import flightbooking.flightbooking.repository.*;


@RestController
@RequestMapping("/api")
public class FlightController {

  @Autowired
  private FlightRepository flightRepository;

  // QUERY
  // http://localhost:8080/api/create-train?trainName=dusky_train&trainNumber=212&source=patna&destination=bangalore&date=17-07-2024&time=23:41
  @GetMapping("/create-flight")
  public Response createFlight(@ModelAttribute Flight flight) {
    flightRepository.save(flight);
    Response response = new Response();
    response.message = "Flight Created Successfully";
    response.status = 200;
    return response;
  }

  @GetMapping("/edit-flight")
  public Response editFlight(@ModelAttribute Flight flight) {
    String flightId = flight.getFlightNumber();

    if (flightRepository.existsById(flightId)) {
      Flight existingFlight = flightRepository.findById(flightId).get();
      if (flight.getFlightName() != null) {
        existingFlight.setFlightName(flight.getFlightName());
      }
      if (flight.getSource() != null) {
        existingFlight.setSource(flight.getSource());
      }
      if (flight.getDestination() != null) {
        existingFlight.setDestination(flight.getDestination());
      }
      if (flight.getDate() != null) {
        existingFlight.setDate(flight.getDate());
      }
      if (flight.getTime() != null) {
        existingFlight.setTime(flight.getTime());
      }

      flightRepository.save(existingFlight);
      Response response = new Response();
      response.message = "Flight Edited Successfully";
      response.status = 200;
      return response;
    } else {
      Response response = new Response();
      response.message = "Flight Not Found";
      response.status = 404;
      return response;
    }
  }

  // QUERY
  // http://localhost:8080/api/delete-train?trainId=212
  @GetMapping("/delete-flight")
  public Response deleteFlight(@RequestParam String flightId) {
    flightRepository.deleteById(flightId);
    Response response = new Response();
    response.message = "Flight Deleted Successfully";
    response.status = 200;
    return response;
  }

  @GetMapping("/all-flights")
  public Iterable<Flight> allFlight() {
    return flightRepository.findAll();
  }

  @GetMapping("/search-flight-by-id")
  public Flight searchFlightById(@RequestParam String flightId) {
    return flightRepository.findById(flightId).get();
  }

  @GetMapping("/search-flight")
  public Iterable<Flight> searchTicket(
    @RequestParam String source,
    @RequestParam String destination,
    @RequestParam String date
  ) {
    // return trainRepository.findAll();
    return flightRepository.findAllBySourceAndDestinationAndDate(
      source,
      destination,
      date
    );
  }
}
