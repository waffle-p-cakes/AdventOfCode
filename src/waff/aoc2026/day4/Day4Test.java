package waff.aoc2026.day4;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day4Test {

    @Test
    public void test1() throws IOException {
        try (InputStream is = Day4Test.class.getResourceAsStream("resources/test1.txt")) {
            Day4 day4 = new Day4();
            assertEquals(3, day4.totalInstructions(is));
        }
    }

    @Test
    public void test2() throws IOException {
        try (InputStream is = Day4Test.class.getResourceAsStream("resources/test2.txt")) {
            Day4 day4 = new Day4();
            assertEquals(2, day4.totalInstructions(is));
        }
    }

    @Test
    public void test3() throws IOException {
        try (InputStream is = Day4Test.class.getResourceAsStream("resources/test3.txt")) {
            Day4 day4 = new Day4();
            assertEquals(5, day4.totalInstructions(is));
        }
    }

    @Test
    public void test4() throws IOException {
        try (InputStream is = Day4Test.class.getResourceAsStream("resources/test4.txt")) {
            Day4 day4 = new Day4();
            assertEquals(4, day4.totalInstructions(is));
        }
    }

    @Test
    public void test5() throws IOException {
        try (InputStream is = Day4Test.class.getResourceAsStream("resources/test5.txt")) {
            Day4 day4 = new Day4();
            assertEquals(1, day4.totalInstructions(is));
        }
    }

    @Test
    public void test6() throws IOException {
        try (InputStream is = Day4Test.class.getResourceAsStream("resources/test6.txt")) {
            Day4 day4 = new Day4();
            assertEquals(1, day4.totalInstructions(is));
        }
    }
}
