package waff.aoc2026.day2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;

public class Day2Test {

    @Test
    public void testPart2() throws Exception {
        Day2 day2 = new Day2();
        try (InputStream is = Day2Test.class.getResourceAsStream("resources/test1.txt")) {
            long distance = day2.process2(is);
            Assertions.assertEquals(103, distance);
        }
    }
}
