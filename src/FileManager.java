import java.io.*;
import java.util.*;

public class FileManager {

    public static List<Room> loadRooms(String path) {
        List<Room> rooms = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                rooms.add(new Room(
                        Integer.parseInt(d[0]),
                        d[1],
                        Double.parseDouble(d[2]),
                        Boolean.parseBoolean(d[3])
                ));
            }
        } catch (Exception e) {
            System.out.println("Error loading rooms");
        }
        return rooms;
    }

    public static void saveRooms(String path, List<Room> rooms) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            for (Room r : rooms) pw.println(r);
        } catch (Exception e) {
            System.out.println("Error saving rooms");
        }
    }

    public static void saveBooking(String path, Booking booking) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path, true))) {
            pw.println(booking);
        } catch (Exception e) {
            System.out.println("Error saving booking");
        }
    }
}
