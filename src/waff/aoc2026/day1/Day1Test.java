package waff.aoc2026.day1;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.InputStream;

public class Day1Test {

    @Test
    public void testPart1() throws Exception {
        Day1 day1 = new Day1();
        try (InputStream is = Day1Test.class.getResourceAsStream("resources/test1.txt")) {
            day1.process(is);
        }
        Assertions.assertEquals(186276, day1.threeMostCommonProduct());
    }

    @Test
    public void testPart2() throws Exception {
        Day1 day1 = new Day1();
        try (InputStream is = Day1Test.class.getResourceAsStream("resources/test1.txt")) {
            day1.process(is);
        }
        Assertions.assertEquals(193050, day1.threeLeastCommonProduct());
    }
}
