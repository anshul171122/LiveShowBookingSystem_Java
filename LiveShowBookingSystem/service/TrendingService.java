package service;

import java.util.*;

public class TrendingService {
    static Map<String, Integer> count = new HashMap<>();
    public static String trendingShow = "";
    static int max = 0;

    static void increment(String show) {
        int c = count.getOrDefault(show, 0) + 1;
        count.put(show, c);
        if (c > max) {
            max = c;
            trendingShow = show;
        }
    }
}
