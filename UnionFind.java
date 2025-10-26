package utils;

import java.util.HashMap;
import java.util.Map;

public class UnionFind {
    private final Map<String, String> parent = new HashMap<>();
    private final Map<String, Integer> rank = new HashMap<>();


    public void makeSet(String x) {
        parent.put(x, x);
        rank.put(x, 0);
    }


    public String find(String x) {
        String p = parent.get(x);
        if (p == null) return null;
        if (!p.equals(x)) {
            parent.put(x, find(p));
        }
        return parent.get(x);
    }


    public boolean union(String x, String y) {
        String rx = find(x);
        String ry = find(y);
        if (rx == null || ry == null) return false;
        if (rx.equals(ry)) return false;
        int rxRank = rank.getOrDefault(rx, 0);
        int ryRank = rank.getOrDefault(ry, 0);
        if (rxRank < ryRank) {
            parent.put(rx, ry);
        } else if (rxRank > ryRank) {
            parent.put(ry, rx);
        } else {
            parent.put(ry, rx);
            rank.put(rx, rxRank + 1);
        }
        return true;
    }
}
