package strategy;

import entity.ShowSlot;

import java.util.*;

public interface RankingStrategy {
    List<ShowSlot> rank(List<ShowSlot> slots);
}
