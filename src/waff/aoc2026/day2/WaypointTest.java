package waff.aoc2026.day2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WaypointTest {

    @Test
    public void testOneStep() {
        assertEquals(1, Waypoint.r.distance(Waypoint.o));
    }

    @Test
    public void testWrap() {
        assertEquals(6, Waypoint.r.distance(Waypoint.r));
    }
}
