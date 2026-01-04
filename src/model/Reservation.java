package model;

import java.util.Date;

public class Reservation {

    private Customer customer;
    private Room room;
    private Date checkInDate;
    private Date checkOutDate;

    public Reservation(Customer customer, Room room,
                       Date checkInDate, Date checkOutDate) {
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    @Override
    public String toString() {
        return customer +
                " booked Room " + room.getRoomNumber() +
                " from " + checkInDate +
                " to " + checkOutDate;
    }
}
