public class Room {
    private int roomNo;
    private String type;
    private double price;
    private boolean available;

    public Room(int roomNo, String type, double price, boolean available) {
        this.roomNo = roomNo;
        this.type = type;
        this.price = price;
        this.available = available;
    }

    public int getRoomNo() { return roomNo; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return roomNo + "," + type + "," + price + "," + available;
    }
}
