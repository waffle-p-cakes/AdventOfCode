package waff.aoc2026.day2;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;

public class Day2 {

    public Day2() {
    }

    public long process(InputStream is) throws Exception {
        long distance = 0;
        Waypoint curr = Waypoint.r;
        try (Reader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            int charCode;
            while ((charCode = reader.read()) != -1) {
                Waypoint next = Waypoint.ofCharCode(charCode);
                distance += curr.distance(next);
                curr = next;
            }
        }
        return distance;
    }

    public long process2(InputStream is) throws Exception {
        StepCounter stepCounter = new StepCounter();
        Waypoint curr = Waypoint.r;
        try (Reader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            int charCode;
            while ((charCode = reader.read()) != -1) {
                Waypoint next = Waypoint.ofCharCode(charCode);
                stepCounter.increment(next);
            }
        }
        long distance = 0;
        while (stepCounter.hasNext()) {
            Waypoint candidate = stepCounter.furthestRemaining(curr);
            distance += curr.distance(candidate);
            stepCounter.decrement(candidate);
            curr = candidate;
        }
        return distance;
    }
}
