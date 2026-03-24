package com.bus.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.bus.db.DBConnection;

public class BookingService {
	 public void viewBuses() {
	        try {
	            Connection con = DBConnection.getConnection();
	            Statement st = con.createStatement();
	            ResultSet rs = st.executeQuery("SELECT * FROM bus");

	            while (rs.next()) {
	                System.out.println(
	                    rs.getInt("id") + " | " +
	                    rs.getString("bus_name") + " | " +
	                    rs.getString("source") + " → " +
	                    rs.getString("destination") + " | Seats: " +
	                    rs.getInt("seats")
	                );
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // Book ticket
	    public void bookTicket(String name, int busId, int seats) {
	        try {
	            Connection con = DBConnection.getConnection();

	            // Check available seats
	            PreparedStatement ps1 = con.prepareStatement(
	                "SELECT seats FROM bus WHERE id=?"
	            );
	            ps1.setInt(1, busId);
	            ResultSet rs = ps1.executeQuery();

	            if (rs.next()) {
	                int available = rs.getInt("seats");

	                if (available >= seats) {

	                    // Insert booking
	                    PreparedStatement ps2 = con.prepareStatement(
	                        "INSERT INTO booking(passenger_name, bus_id, seats_booked) VALUES (?, ?, ?)"
	                    );
	                    ps2.setString(1, name);
	                    ps2.setInt(2, busId);
	                    ps2.setInt(3, seats);
	                    ps2.executeUpdate();

	                    // Update seats
	                    PreparedStatement ps3 = con.prepareStatement(
	                        "UPDATE bus SET seats = seats - ? WHERE id=?"
	                    );
	                    ps3.setInt(1, seats);
	                    ps3.setInt(2, busId);
	                    ps3.executeUpdate();

	                    System.out.println("✅ Ticket booked successfully!");
	                } else {
	                    System.out.println("❌ Not enough seats available.");
	                }
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
