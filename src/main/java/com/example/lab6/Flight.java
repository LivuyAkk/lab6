package com.example.lab6;

import java.time.LocalDateTime;

public class Flight {
    public long id;
	public String departure;
	public String arrival;
	public LocalDateTime departureDate;
	public LocalDateTime arrivalDate;
	public int price;
	public long flight_number;
	public LocalDateTime creation_date;
	
	public Flight(long id, String departure, String arrival, LocalDateTime departureDate, 
	LocalDateTime arrivalDate, int price, long flight_number){
		this.id = id;
		this.departure = departure;
		this.arrival = arrival;
		this.departureDate = departureDate;
		this.arrivalDate = arrivalDate;
		this.price = price;
		this.flight_number = flight_number;
		this.creation_date = LocalDateTime.now();
	}
}

