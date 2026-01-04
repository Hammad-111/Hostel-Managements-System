package src.models;

/*
 * Customer.java
 * Developed by: Muhammad Ali Zafar
 * 
 * Represents a person booking the room.
 */
public class Customer {
    private String name;
    private String contactNumber;
    private String idCard;

    public Customer(String name, String contactNumber, String idCard) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.idCard = idCard;
    }

    public String getName() { return name; }
    public String getContactNumber() { return contactNumber; }
    public String getIdCard() { return idCard; }
}
