package strategy;

import entity.ShowSlot;

import java.util.*;

public class StartTimeRankingStrategy implements RankingStrategy {
    public List<ShowSlot> rank(List<ShowSlot> slots) {
        slots.sort(Comparator.comparingInt(s -> s.slot.start));
        return slots;
    }
}
