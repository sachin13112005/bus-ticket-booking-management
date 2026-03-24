package com.bus.main;

import java.util.Scanner;
import com.bus.service.BookingService;

public class MainApp {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        BookingService service = new BookingService();

	        while (true) {
	            System.out.println("\n===== BUS BOOKING SYSTEM =====");
	            System.out.println("1. View Buses");
	            System.out.println("2. Book Ticket");
	            System.out.println("3. Exit");
	            System.out.print("Enter choice: ");

	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    service.viewBuses();
	                    break;

	                case 2:
	                    sc.nextLine(); // clear buffer
	                    System.out.print("Enter Name: ");
	                    String name = sc.nextLine();

	                    System.out.print("Enter Bus ID: ");
	                    int busId = sc.nextInt();

	                    System.out.print("Enter Seats: ");
	                    int seats = sc.nextInt();

	                    service.bookTicket(name, busId, seats);
	                    break;

	                case 3:
	                    System.out.println("Thank you!");
	                    System.exit(0);

	                default:
	                    System.out.println("Invalid choice!");
	            }
	        }

	}

}
