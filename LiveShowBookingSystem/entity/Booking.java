package entity;

public class Booking {
    public String bookingId;
    public String user;
    public String showName;
    public TimeSlot slot;
    public int persons;

    public Booking(String bookingId, String user, String showName, TimeSlot slot, int persons) {
        this.bookingId = bookingId;
        this.user = user;
        this.showName = showName;
        this.slot = slot;
        this.persons = persons;
    }
}
