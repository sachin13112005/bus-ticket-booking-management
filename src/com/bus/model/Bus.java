package com.bus.model;

public class Bus {
	private int id;
	private String name;
	private String source;
	private String destination;
	private int seats;

	public Bus(int id, String name, String source, String destination, int seats) {
		this.id = id;
		this.name = name;
		this.source = source;
		this.destination = destination;
		this.seats = seats;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getSource() {
		return source;
	}

	public String getDestination() {
		return destination;
	}

	public int getSeats() {
		return seats;
	}

}
