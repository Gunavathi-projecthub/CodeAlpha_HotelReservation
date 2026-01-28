import java.util.Scanner;

public class HotelReservationApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HotelService service = new HotelService();

        while (true) {
            System.out.println("\n=== HOTEL RESERVATION SYSTEM ===");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. View Booking");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter room type (Standard/Deluxe/Suite): ");
                    String type = sc.nextLine();
                    System.out.println(service.searchRooms(type));
                    break;

                case 2:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter room number: ");
                    int roomNo = sc.nextInt();
                    System.out.print("Enter days: ");
                    int days = sc.nextInt();
                    System.out.println(service.bookRoom(name, roomNo, days));
                    break;

                case 3:
                    System.out.print("Enter Booking ID: ");
                    String bid = sc.nextLine();
                    System.out.println(service.viewBooking(bid));
                    break;

                case 4:
                    System.out.print("Enter Booking ID: ");
                    String cid = sc.nextLine();
                    System.out.println(service.cancelBooking(cid));
                    break;

                case 5:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
