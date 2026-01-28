import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

public class HotelService {

    private List<Room> rooms;
    private final String ROOM_FILE = "data/rooms.txt";
    private final String BOOKING_FILE = "data/bookings.txt";

    public HotelService() {
        rooms = FileManager.loadRooms(ROOM_FILE);
    }

    public String searchRooms(String type) {
        StringBuilder sb = new StringBuilder("Available " + type + " Rooms:\n");
        boolean found = false;

        for (Room r : rooms) {
            if (r.getType().equalsIgnoreCase(type) && r.isAvailable()) {
                sb.append("Room ").append(r.getRoomNo())
                  .append(" - Rs:").append(r.getPrice()).append("\n");
                found = true;
            }
        }
        return found ? sb.toString() : "No rooms available";
    }

    public String bookRoom(String name, int roomNo, int days) {
        for (Room r : rooms) {
            if (r.getRoomNo() == roomNo && r.isAvailable()) {
                double amount = r.getPrice() * days;
                String bookingId = "BKG" + System.currentTimeMillis();

                Booking booking = new Booking(
                        bookingId, name, roomNo, r.getType(),
                        days, amount, LocalDateTime.now()
                );

                r.setAvailable(false);
                FileManager.saveRooms(ROOM_FILE, rooms);
                FileManager.saveBooking(BOOKING_FILE, booking);

                return "Booking Successful!\nBooking ID: " + bookingId +
                       "\nAmount: Rs:" + amount;
            }
        }
        return "Room not available";
    }

    public String cancelBooking(String bookingId) {
        try {
            File input = new File(BOOKING_FILE);
            File temp = new File("data/temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(input));
            PrintWriter pw = new PrintWriter(new FileWriter(temp));

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                if (line.startsWith(bookingId)) {
                    String[] d = line.split(",");
                    int roomNo = Integer.parseInt(d[2]);
                    for (Room r : rooms) {
                        if (r.getRoomNo() == roomNo) {
                            r.setAvailable(true);
                            break;
                        }
                    }
                    found = true;
                } else {
                    pw.println(line);
                }
            }

            br.close();
            pw.close();
            input.delete();
            temp.renameTo(input);

            FileManager.saveRooms(ROOM_FILE, rooms);
            return found ? "Booking Cancelled" : "Booking ID not found";

        } catch (Exception e) {
            return "Error cancelling booking";
        }
    }

    public String viewBooking(String bookingId) {
        try (BufferedReader br = new BufferedReader(new FileReader(BOOKING_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith(bookingId)) {
                    String[] d = line.split(",");
                    return "Booking ID: " + d[0] +
                           "\nName: " + d[1] +
                           "\nRoom No: " + d[2] +
                           "\nType: " + d[3] +
                           "\nDays: " + d[4] +
                           "\nAmount: Rs:" + d[5] +
                           "\nTime: " + d[6];
                }
            }
        } catch (Exception e) {
            return "Error reading booking";
        }
        return "Booking not found";
    }
}
