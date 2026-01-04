package src.models;

/*
 * DeluxeRoom.java
 * Developed by: Muhammad Ali Zafar
 * 
 * A premium room option with an added luxury tax.
 */
public class DeluxeRoom extends Room {
    private double luxuryTax = 0.15; // 15% luxury tax applied

    public DeluxeRoom(String roomNumber) {
        super(roomNumber, 120.0); // Base price for deluxe room
    }

    @Override
    public String getRoomType() {
        return "Deluxe";
    }

    @Override
    public double calculateTotalRate(int days) {
        double subtotal = getBasePrice() * days;
        return subtotal + (subtotal * luxuryTax);
    }
}
