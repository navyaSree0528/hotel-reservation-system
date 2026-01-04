package model;

public class Room {

    private String roomNumber;
    private RoomType roomType;
    private double price;

    public Room(String roomNumber, RoomType roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Room " + roomNumber + " | " + roomType + " | ₹" + price + " per night";
    }
}
