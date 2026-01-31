package HotelRoomBookingSystem;

import java.sql.Date;
import java.util.Scanner;

public class HotelMain {

    public static void main(String[] args) {

        HotelService service = new HotelService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.View Rooms 2.Book Room 3.Checkout 4.View Bookings 5.Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    service.showAvailableRooms();
                    break;

                case 2:
                    System.out.print("Room No: ");
                    int room = sc.nextInt();

                    System.out.print("Customer Name: ");
                    String name = sc.next();

                    System.out.print("Check-in Date (yyyy-mm-dd): ");
                    Date in = Date.valueOf(sc.next());

                    System.out.print("Check-out Date (yyyy-mm-dd): ");
                    Date out = Date.valueOf(sc.next());

                    service.bookRoom(new HotelDTO(room, name, in, out));
                    break;

                case 3:
                    System.out.print("Room No: ");
                    service.checkoutRoom(sc.nextInt());
                    break;

                case 4:
                    service.viewBookings();
                    break;

                case 5:
                    System.out.println("Thank you for using Hotel Booking System!");
                    System.exit(0);
            }
        }
    }
}
