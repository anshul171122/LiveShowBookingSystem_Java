package entity;

import java.util.*;

public class ShowSlot {
    public TimeSlot slot;
    public int capacity;
    public int totalCapacity;
    public Queue<Booking> waitlist = new LinkedList<>();

    public ShowSlot(TimeSlot slot, int capacity) {
        this.slot = slot;
        this.capacity = capacity;
        this.totalCapacity = capacity;
    }
}
