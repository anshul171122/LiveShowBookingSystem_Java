package entity;

import java.util.*;

public class LiveShow {
    public String name;
    public Genre genre;
    public Map<TimeSlot, ShowSlot> slots = new HashMap<>();

    public LiveShow(String name, Genre genre) {
        this.name = name;
        this.genre = genre;
    }
}
