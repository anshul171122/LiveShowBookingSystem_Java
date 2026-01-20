package service;

import entity.Booking;
import entity.LiveShow;
import entity.ShowSlot;
import entity.TimeSlot;
import repository.BookingRepository;

import java.util.List;

public class BookingService {
    private final BookingRepository bookingRepository;
    private int counter = 1;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public String book(String user, LiveShow show, TimeSlot slot, int persons) {


        for (Booking existing : bookingRepository.findByUser(user)) {
            if (existing.slot.equals(slot)) {
                throw new RuntimeException(
                        "User already has a booking in this time slot"
                );
            }
        }

        ShowSlot ss = show.slots.get(slot);
        if (ss == null) {
            throw new RuntimeException("Slot not available");
        }

        if (persons > ss.totalCapacity) {
            throw new RuntimeException(
                    "Requested persons exceed slot capacity"
            );
        }

        String id = "B" + counter++;
        Booking booking = new Booking(id, user, show.name, slot, persons);

        if (ss.capacity >= persons) {
            ss.capacity -= persons;
            bookingRepository.save(booking);
            TrendingService.increment(show.name);
            System.out.println(booking.user+" Booked. Booking id: " + id);
        } else {
            ss.waitlist.add(booking);
            System.out.println(booking.user + " Added to waitlist");
        }
        return id;
    }

    public void cancel(String bookingId, LiveShow show) {
        Booking booking = bookingRepository.findById(bookingId);
        bookingRepository.delete(bookingId);

        ShowSlot ss = show.slots.get(booking.slot);
        ss.capacity += booking.persons;
        System.out.println("Booking Cancelled");

        if (!ss.waitlist.isEmpty()) {
            Booking next = ss.waitlist.peek();
            if (ss.capacity >= next.persons) {
                ss.waitlist.poll();
                ss.capacity -= next.persons;
                bookingRepository.save(next);
                TrendingService.increment(show.name);
                System.out.println("Waitlisted booking confirmed: " + next.bookingId);
            }
        }
    }

    public void viewBookingsByUser(String user) {
        List<Booking> bookings = bookingRepository.findByUser(user);

        if (bookings.isEmpty()) {
            System.out.println("No bookings found for user: " + user);
            return;
        }

        System.out.println("Bookings for user: " + user);
        for (Booking b : bookings) {
            System.out.println(
                    b.showName + " | " +
                            b.slot + " | Persons: " + b.persons
            );
        }
    }

    public void viewBookingsByShow(String showName) {
        List<Booking> bookings = bookingRepository.findByShow(showName);

        if (bookings.isEmpty()) {
            System.out.println("No bookings found for show: " + showName);
            return;
        }

        System.out.println("Bookings for show: " + showName);
        for (Booking b : bookings) {
            System.out.println(
                    "User: " + b.user + " | " +
                            b.slot + " | Persons: " + b.persons
            );
        }
    }
}