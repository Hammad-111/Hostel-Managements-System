package src.logic;

import src.models.*;
import java.util.ArrayList;
import java.util.List;

/*
 * ReservationManager.java
 * Developed by: Muhammad Ali Zafar
 * 
 * The brain of the operation. This class manages all the rooms
 * and handles the booking process.
 */
public class ReservationManager {
    private List<Room> roomInventory;
    private List<Reservation> bookingHistory;

    public ReservationManager() {
        roomInventory = new ArrayList<>();
        bookingHistory = new ArrayList<>();
        initializeRooms();
    }

    private void initializeRooms() {
        // Pre-populating the hotel with some dummy rooms for testing
        roomInventory.add(new StandardRoom("101"));
        roomInventory.add(new StandardRoom("102"));
        roomInventory.add(new DeluxeRoom("201"));
        roomInventory.add(new DeluxeRoom("202"));
        roomInventory.add(new StandardRoom("103"));
    }

    public List<Room> getAllRooms() {
        return roomInventory;
    }

    public List<Room> getAvailableRooms() {
        List<Room> available = new ArrayList<>();
        // Check which rooms are free right now
        for (Room r : roomInventory) {
            if (!r.isOccupied()) {
                available.add(r);
            }
        }
        return available;
    }

    /*
     * Main booking function.
     * Returns null if the room is already taken (just in case).
     */
    public Reservation bookRoom(Customer customer, Room room, int durationInDays) {
        if (room.isOccupied()) {
            return null; // Should be handled by UI, but safety first
        }
        
        Reservation newBooking = new Reservation(customer, room, durationInDays);
        bookingHistory.add(newBooking);
        return newBooking;
    }

    public List<Reservation> getAllReservations() {
        return bookingHistory;
    }
}
