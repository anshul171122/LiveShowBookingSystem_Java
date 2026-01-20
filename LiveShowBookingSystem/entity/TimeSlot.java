package entity;

import java.util.Objects;

public class TimeSlot {
    public int start;
    public int end;

    public TimeSlot(int start, int end) {
        if (end - start != 1) {
            throw new IllegalArgumentException("Sorry, show timings are of 1 hour only");
        }
        this.start = start;
        this.end = end;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof TimeSlot)) return false;
        TimeSlot t = (TimeSlot) o;
        return start == t.start && end == t.end;
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }

    @Override
    public String toString() {
        return start + ":00-" + end + ":00";
    }
}
