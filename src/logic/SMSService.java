package src.logic;

/*
 * SMSService.java
 * Developed by: Muhammad Ali Zafar
 * 
 * Simulated service to send booking confirmations via SMS.
 * In a real app, this would use Twilio or a local gateway.
 */
public class SMSService {
    // Simulated API Key for educational purposes
    private static final String API_KEY = "HOSTEL_RESERVATION_API_XY789";
    
    public static boolean sendBookingConfirmation(String contactNumber, String roomNumber, double amount) {
        System.out.println("--- API CALL INITIATED ---");
        System.out.println("Authenticating using API_KEY: " + API_KEY);
        
        // Simulating the message payload
        String message = String.format(
            "Booking Confirmed! Room %s reserved. Total: $%.2f. Thank you for choosing us!",
            roomNumber, amount
        );
        
        System.out.println("Sending SMS to: " + contactNumber);
        System.out.println("Message: " + message);
        System.out.println("--- SMS SENT SUCCESSFULLY ---");
        
        return true; // Simulate success
    }
}
