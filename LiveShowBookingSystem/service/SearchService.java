package service;

import entity.Genre;
import entity.LiveShow;
import entity.ShowSlot;
import strategy.RankingStrategy;
import strategy.StartTimeRankingStrategy;

import java.util.*;
class ShowSlotView {
    String showName;
    ShowSlot slot;

    ShowSlotView(String showName, ShowSlot slot) {
        this.showName = showName;
        this.slot = slot;
    }
}

public class SearchService {
    private RankingStrategy rankingStrategy = new StartTimeRankingStrategy();

    public void searchByGenre(Collection<LiveShow> shows, Genre genre) {
        List<ShowSlotView> result = new ArrayList<>();

        for (LiveShow show : shows) {
            if (show.genre == genre) {
                for (ShowSlot ss : show.slots.values()) {
                    if (ss.capacity > 0) {
                        result.add(new ShowSlotView(show.name, ss));
                    }
                }
            }
        }

        // sort by start time (default ranking)
        result.sort(Comparator.comparingInt(v -> v.slot.slot.start));

        for (ShowSlotView v : result) {
            System.out.println(
                    v.showName + ": (" +
                            v.slot.slot + ") " +
                            v.slot.capacity
            );
        }
    }
}