package src.models;

/*
 * Reservation.java
 * Developed by: Muhammad Ali Zafar
 * 
 * Stores the details of a confirmed booking.
 * Links a Customer to a Room for a specific duration.
 */
public class Reservation {
    private Customer customer;
    private Room room;
    private int numberOfDays;
    private double totalPrice;

    public Reservation(Customer customer, Room room, int numberOfDays) {
        this.customer = customer;
        this.room = room;
        this.numberOfDays = numberOfDays;
        this.totalPrice = room.calculateTotalRate(numberOfDays);
        room.setOccupied(true);
    }

    public Customer getCustomer() { return customer; }
    public Room getRoom() { return room; }
    public int getNumberOfDays() { return numberOfDays; }
    public double getTotalPrice() { return totalPrice; }
}
