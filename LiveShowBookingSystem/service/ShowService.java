package service;

import entity.Genre;
import entity.LiveShow;
import entity.ShowSlot;
import repository.ShowRepository;

import java.util.*;

public class ShowService {
    private final ShowRepository showRepository;

    public ShowService(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    public void registerShow(String name, Genre genre) {
        if (showRepository.exists(name)) throw new RuntimeException("Show exists");
        showRepository.save(new LiveShow(name, genre));
        System.out.println(name + " show is registered !!");
    }

    public void onboardSlots(String showName, List<ShowSlot> slots) {
        LiveShow show = showRepository.findByName(showName);
        for (ShowSlot ss : slots) {
            if (show.slots.containsKey(ss.slot))
                throw new RuntimeException("Overlapping slot");
            show.slots.put(ss.slot, ss);
        }
        System.out.println("Done!");
    }
}