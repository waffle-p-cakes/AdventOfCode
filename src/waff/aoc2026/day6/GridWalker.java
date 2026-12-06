package waff.aoc2026.day6;

import java.util.*;

public class GridWalker {

    public static Integer findCenter(Grid grid) {
        Set<Integer> closedSet = new HashSet<>();
        Deque<Integer> openSet = new ArrayDeque<>();
        grid.findCorners().forEach(openSet::addLast);
        while (openSet.size() > 1) {
            Integer cursor = openSet.removeFirst();
            if (closedSet.contains(cursor)) {
                continue;
            }
            closedSet.add(cursor);
            grid.getNeighbors(cursor).stream().filter((n) -> !closedSet.contains(n)).forEach(openSet::addLast);
        }
        return openSet.getFirst();
    }

    //Find a shortest path between points.
    public static List<Integer> shortestPath(Integer a, Integer b, Grid grid) {
        Set<Integer> closedSet = new HashSet<>();
        Deque<List<Integer>> openSet = new ArrayDeque<>();
        openSet.addLast(Collections.singletonList(a));
        while(!openSet.isEmpty()) {
            List<Integer> cursor = openSet.removeFirst();
            closedSet.add(cursor.getLast());
            for (Integer neighbor : grid.getNeighbors(cursor.getLast())) {
                if (closedSet.contains(neighbor)) {
                    continue;
                } else if (neighbor.equals(b)){
                    List<Integer> output = new ArrayList<>(cursor);
                    output.add(b);
                    return output;
                } else if (openSet.stream().anyMatch((p) -> p.getLast().equals(neighbor))){
                    continue;
                }
                List<Integer> candidate = new ArrayList<>(cursor);
                candidate.add(neighbor);
                openSet.addLast(candidate);
            }
        }
        return null;
    }

    //Given a starting point and a known location, find the distance to the target and return the
    //set of the target's possible coordinates given that distance.
    public static Set<Pair> findPossibleLocations(PlacedLight source, Integer target, Grid grid) {
        Integer distance = Optional.ofNullable(
                shortestPath(source.getLightNumber(), target, grid)).map(List::size)
                .orElse(-1);
        if (distance < 0) {
            return new HashSet<>();
        }
        distance--; //The path contains the source, so its length will be the distance +1.
        Integer centerX = source.getXCoordinate();
        Integer centerY = source.getYCoordinate();
        Set<Pair> output = new HashSet<>();
        for (int y = 0; y <= distance; y++) {
            output.add(new Pair(centerX-distance+y, centerY+y)); //Far left skew up
            output.add(new Pair(centerX+distance-y, centerY+y)); //Far right skew up
            output.add(new Pair(centerX-distance+y, centerY-y)); //Far left skew down
            output.add(new Pair(centerX+distance-y, centerY-y)); //Far right skew down
        }
        return output;
    }

    public static Set<Pair> triangulate(Integer target, Grid grid, List<PlacedLight> sources) {
        if (sources.isEmpty()) {
            return new HashSet<>();
        }
        PlacedLight firstSource = sources.getFirst();
        Set<Pair> output = findPossibleLocations(firstSource, target, grid);
        for (int i = 1; i < sources.size(); i++) {
            Set<Pair> next = findPossibleLocations(sources.get(i), target, grid);
            output.retainAll(next);
        }
        return output;
    }

    public static Pair iterativeTriangulation(Integer target, Grid grid, List<PlacedLight> initialSources) {
        List<PlacedLight> currentSources = new ArrayList<>(initialSources);
        boolean changed;
        do {
            changed = false;
            Set<Pair> targetLocation = triangulate(target, grid, currentSources);
            if (targetLocation.size() == 1) {
                return targetLocation.stream().findFirst().get();
            } else {
                Set<PlacedLight> placedLights = new HashSet<>();
                for (Integer light : grid.allLights()) {
                    if (currentSources.stream().map(PlacedLight::getLightNumber)
                            .anyMatch((n) -> n.equals(light))){
                        continue;
                    }
                    Set<Pair> locations = triangulate(light, grid, currentSources);
                    if (locations.size() == 1) {
                        Pair location = locations.stream().findFirst().get();
                        placedLights.add(new PlacedLight(light, location.getA(), location.getB()));
                    }
                }
                for (PlacedLight placedLight : placedLights) {
                    if (!currentSources.contains(placedLight)) {
                        currentSources.add(placedLight);
                        changed = true;
                    }
                }
            }
        } while (changed);
        return new Pair(-1, -1);
    }
}
