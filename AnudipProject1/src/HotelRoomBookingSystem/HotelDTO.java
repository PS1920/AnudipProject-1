package HotelRoomBookingSystem;

import java.sql.Date;

public class HotelDTO {

    // Room details
    private int roomNo;
    private String roomType;
    private double price;
    private boolean available;

    // Booking details
    private String customerName;
    private Date checkinDate;
    private Date checkoutDate;

    // Constructor for room details
    public HotelDTO(int roomNo, String roomType, double price, boolean available) {
        this.roomNo = roomNo;
        this.roomType = roomType;
        this.price = price;
        this.available = available;
    }

    // Constructor for booking details
    public HotelDTO(int roomNo, String customerName, Date checkinDate, Date checkoutDate) {
        this.roomNo = roomNo;
        this.customerName = customerName;
        this.checkinDate = checkinDate;
        this.checkoutDate = checkoutDate;
    }

    public int getRoomNo() {
        return roomNo;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Date getCheckinDate() {
        return checkinDate;
    }

    public Date getCheckoutDate() {
        return checkoutDate;
    }
}
