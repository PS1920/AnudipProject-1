package HotelRoomBookingSystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HotelDAOImpl implements HotelDAO {

    private Connection con;

    public HotelDAOImpl() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hoteldb",
                "root",
                "root"
            );
            System.out.println("✅ Database Connected");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<HotelDTO> getAvailableRooms() {
        List<HotelDTO> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM rooms WHERE available=true";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new HotelDTO(
                        rs.getInt("room_no"),
                        rs.getString("type"),
                        rs.getDouble("price"),
                        rs.getBoolean("available")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void bookRoom(HotelDTO hotel) {
        try {
            String insert = "INSERT INTO bookings(room_no, customer_name, checkin_date, checkout_date) VALUES (?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(insert);
            ps.setInt(1, hotel.getRoomNo());
            ps.setString(2, hotel.getCustomerName());
            ps.setDate(3, hotel.getCheckinDate());
            ps.setDate(4, hotel.getCheckoutDate());
            ps.executeUpdate();

            String update = "UPDATE rooms SET available=false WHERE room_no=?";
            PreparedStatement ps2 = con.prepareStatement(update);
            ps2.setInt(1, hotel.getRoomNo());
            ps2.executeUpdate();

            System.out.println("✅ Room booked successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void checkoutRoom(int roomNo) {
        try {
            String sql = "UPDATE rooms SET available=true WHERE room_no=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, roomNo);
            ps.executeUpdate();
            System.out.println("✅ Checkout successful");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<String> getAllBookings() {
        List<String> list = new ArrayList<>();
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM bookings");

            while (rs.next()) {
                list.add(
                    "BookingID: " + rs.getInt(1) +
                    " | Room: " + rs.getInt(2) +
                    " | Name: " + rs.getString(3)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
