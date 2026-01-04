package src.models;

/*
 * Room.java
 * Developed by: Muhammad Ali Zafar
 * 
 * Abstract base class for all room types.
 * Defines the common properties like price and occupancy status.
 */
public abstract class Room {
    private String roomNumber;
    private double basePrice;
    private boolean isOccupied;

    public Room(String roomNumber, double basePrice) {
        this.roomNumber = roomNumber;
        this.basePrice = basePrice;
        this.isOccupied = false;
    }

    // Encapsulation: getters and setters
    public String getRoomNumber() { return roomNumber; }
    public double getBasePrice() { return basePrice; }
    public boolean isOccupied() { return isOccupied; }
    public void setOccupied(boolean occupied) { isOccupied = occupied; }

    // Abstraction and Polymorphism
    public abstract String getRoomType();
    public abstract double calculateTotalRate(int days);

    @Override
    public String toString() {
        return getRoomType() + " Room - " + roomNumber + " ($" + basePrice + "/day)";
    }
}
