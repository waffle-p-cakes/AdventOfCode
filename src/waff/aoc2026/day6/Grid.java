package waff.aoc2026.day6;

import java.util.*;
import java.util.stream.Collectors;

public class Grid {

    private final Map<Integer, Set<Integer>> lightGrid;

    public Grid() {
        this.lightGrid = new HashMap<>();
    }

    public void addLight(Integer light, Integer ... neighbors) {
        lightGrid.putIfAbsent(light, new HashSet<>());

        for (Integer neighbor : neighbors) {
            lightGrid.putIfAbsent(neighbor, new HashSet<>());
            lightGrid.get(light).add(neighbor);
            lightGrid.get(neighbor).add(light);
        }
    }

    public Set<Integer> getNeighbors(Integer lightName) {
        return lightGrid.get(lightName);
    }

    public Set<Integer> findCorners() {
        return lightGrid.entrySet().stream()
                .filter((e) -> e.getValue().size() == 2)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());
    }

    public Set<Integer> allLights() {
        return new HashSet<>(lightGrid.keySet());
    }
}
