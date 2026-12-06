package waff.aoc2026.day2;

import java.io.InputStream;

public class Driver {

    static void main(String[] args) throws Exception {
        Day2 day2 = new Day2();
        try (InputStream is = Driver.class.getResourceAsStream("resources/input.txt")) {
            long distance = day2.process2(is);
            System.out.println(distance);
        }
    }
}
