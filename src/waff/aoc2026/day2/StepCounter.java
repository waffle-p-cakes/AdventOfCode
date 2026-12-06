package waff.aoc2026.day2;

import java.util.HashMap;
import java.util.Map;

public class StepCounter {

    private final Map<Waypoint, Integer> stepCounts;
    private long stepCounter;

    public StepCounter() {
        stepCounts = new HashMap<>();
        stepCounter = 0;
    }

    public void increment(Waypoint waypoint) {
        Integer current = stepCounts.computeIfAbsent(waypoint, (k) -> 0);
        current++;
        stepCounts.put(waypoint,current);
        stepCounter++;
    }

    public void decrement(Waypoint waypoint) {
        Integer current = stepCounts.get(waypoint);
        if (current == null) {
            throw new IllegalStateException("huh?");
        }
        current--;
        stepCounts.put(waypoint,current);
        stepCounter--;
    }

    public Waypoint furthestRemaining(Waypoint current) {
        for (int distance = 6; distance > 0; distance--) {
            Waypoint candidate = null;
            for (Waypoint wp : Waypoint.values()) {
                if (current.distance(wp) == distance) {
                    candidate = wp;
                }
            }
            if (candidate == null) {
                throw new IllegalStateException("wait.");
            }
            if (stepCounts.computeIfAbsent(candidate, (k) -> 0) > 0) {
                return candidate;
            }
        }
        throw new IllegalStateException("Not sure how we got here.");
    }

    public boolean hasNext() {
        return stepCounter > 0;
    }
}
