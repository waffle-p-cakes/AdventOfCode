package waff.aoc2026.day1;

import java.io.InputStream;
import java.util.Scanner;

public class Driver {

    static void main(String[] args) throws Exception {
        Day1 day1 = new Day1();
        try (InputStream is = Driver.class.getResourceAsStream("resources/input1.txt")) {
            day1.process(is);
        }
        System.out.println("Most: " + day1.threeMostCommonProduct());
        System.out.println("Least: " + day1.threeLeastCommonProduct());
    }
}
