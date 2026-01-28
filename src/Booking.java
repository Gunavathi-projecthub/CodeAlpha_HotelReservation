import java.time.LocalDateTime;

public class Booking {
    private String bookingId;
    private String name;
    private int roomNo;
    private String roomType;
    private int days;
    private double amount;
    private LocalDateTime time;

    public Booking(String bookingId, String name, int roomNo,
                   String roomType, int days, double amount, LocalDateTime time) {
        this.bookingId = bookingId;
        this.name = name;
        this.roomNo = roomNo;
        this.roomType = roomType;
        this.days = days;
        this.amount = amount;
        this.time = time;
    }

    @Override
    public String toString() {
        return bookingId + "," + name + "," + roomNo + "," +
               roomType + "," + days + "," + amount + "," + time;
    }
}
