package repository;

import entity.LiveShow;

import java.util.*;

public class ShowRepository {
    private final Map<String, LiveShow> shows = new HashMap<>();

    public void save(LiveShow show) {
        shows.put(show.name, show);
    }

    public LiveShow findByName(String name) {
        return shows.get(name);
    }

    public boolean exists(String name) {
        return shows.containsKey(name);
    }

    public Collection<LiveShow> findAll() {
        return shows.values();
    }
}
