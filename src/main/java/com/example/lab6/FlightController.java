package com.example.lab6;

import com.example.lab6.Flight;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flights")
public class FlightController{
	private static final ArrayList<Flight> flights = new ArrayList<>(List.of(
		new Flight(0L, "Kyiv","London",LocalDateTime.of(2025,1,21,10,0),LocalDateTime.of(2025,1,21,12,0),100,1L),
		new Flight(1L, "Odesa","Berlin",LocalDateTime.of(2025,1,22,14,0),LocalDateTime.of(2025,1,22,15,0),100,2L),
		new Flight(2L, "Kharkiv","Amsterdam",LocalDateTime.of(2025,1,23,6,0),LocalDateTime.of(2025,1,23,8,0),100,3L)
	));
	
	@GetMapping()
	public List<Flight> getAllFlights(){
		return flights;
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Flight> getFlight(@PathVariable Long id){
		Optional<Flight> flight = flights.stream()
									.filter(x -> (x.id == id))
									.findFirst();
		
		if (flight.isPresent()){
			return ResponseEntity.ok().body(flight.get());
		}else{
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	private static int counter = flights.size();
	
	@PostMapping("/create")
	public ResponseEntity<Flight> createFlight(@RequestBody Flight newFlight){
		newFlight.id = counter;
		counter++;
		flights.add(newFlight);
		
		return new ResponseEntity<>(newFlight, HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity deleteFlight(@PathVariable Long id){
		Optional<Flight> flight = flights.stream()
									.filter(x -> (x.id == id))
									.findFirst();
		
		if (flight.isPresent()){
			flights.remove(flight.get());
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}else{
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
}