package HotelRoomBookingSystem;

import java.util.List;

public class HotelService {

    private HotelDAO dao = new HotelDAOImpl();

    public void showAvailableRooms() {
        List<HotelDTO> rooms = dao.getAvailableRooms();

        if (rooms.isEmpty()) {
            System.out.println("❌ No rooms available");
            return;
        }

        for (HotelDTO r : rooms) {
            System.out.println(
                r.getRoomNo() + " | " +
                r.getRoomType() + " | ₹" +
                r.getPrice()
            );
        }
    }

    public void bookRoom(HotelDTO hotel) {
        dao.bookRoom(hotel);
    }

    public void checkoutRoom(int roomNo) {
        dao.checkoutRoom(roomNo);
    }

    public void viewBookings() {
        List<String> bookings = dao.getAllBookings();
        if (bookings.isEmpty()) {
            System.out.println("❌ No bookings found");
            return;
        }
        for (String s : bookings) {
            System.out.println(s);
        }
    }
}
