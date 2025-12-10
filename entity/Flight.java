package flightbooking.flightbooking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Flight {

  @Id
  private String flight_number;

  private String flight_name;
  private String source;
  private String destination;
  private String date;
  private String time;

  public String getFlightNumber() {
    return flight_number;
  }

  public void setFlightNumber(String flightNumber) {
    this.flight_number = flightNumber;
  }

  public String getFlightName() {
    return flight_name;
  }

  public void setFlightName(String flightName) {
    this.flight_name = flightName;
  }

  public String getSource() {
    return source;
  }

  public void setSource(String source) {
    this.source = source;
  }

  public String getDestination() {
    return destination;
  }

  public void setDestination(String destination) {
    this.destination = destination;
  }


  public String getDate() {
    return date;
  }

  public void setDate(String date) {
    this.date = date;
  }

  public String getTime() {
    return time;
  }

  public void setTime(String time) {
    this.time = time;
  }
}
