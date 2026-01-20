package repository;

import entity.Booking;

import java.util.*;

public class BookingRepository {
    private final Map<String, Booking> bookings = new HashMap<>();

    public void save(Booking booking) {
        bookings.put(booking.bookingId, booking);
    }

    public Booking findById(String id) {
        return bookings.get(id);
    }

    public void delete(String id) {
        bookings.remove(id);
    }

    public List<Booking> findByUser(String user) {
        List<Booking> result = new ArrayList<>();
        for (Booking b : bookings.values()) {
            if (b.user.equals(user)) {
                result.add(b);
            }
        }
        return result;
    }

    public List<Booking> findByShow(String showName) {
        List<Booking> result = new ArrayList<>();
        for (Booking b : bookings.values()) {
            if (b.showName.equals(showName)) {
                result.add(b);
            }
        }
        return result;
    }
}
