package HotelRoomBookingSystem;

import java.util.List;

public interface HotelDAO {

    List<HotelDTO> getAvailableRooms();
    void bookRoom(HotelDTO hotel);
    void checkoutRoom(int roomNo);
    List<String> getAllBookings();
}
