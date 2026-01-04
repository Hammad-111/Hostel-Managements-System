package src.models;

/*
 * StandardRoom.java
 * Developed by: Muhammad Ali Zafar
 * 
 * Basic economical room option. No extra taxes.
 */
public class StandardRoom extends Room {
    public StandardRoom(String roomNumber) {
        super(roomNumber, 50.0); // Base price for standard room
    }

    @Override
    public String getRoomType() {
        return "Standard";
    }

    @Override
    public double calculateTotalRate(int days) {
        return getBasePrice() * days;
    }
}
