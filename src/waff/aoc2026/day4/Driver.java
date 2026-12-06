package waff.aoc2026.day4;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Driver {

    static void main(String[] args) throws Exception {
        try (InputStream is = Driver.class.getResourceAsStream("resources/input.txt")) {
            Day4 day4 = new Day4();
            System.out.println("Separate Barcodes: " + day4.totalInstructions(is));
        }
        try (InputStream is = Driver.class.getResourceAsStream("resources/input.txt")) {
            Day4 day4 = new Day4();
            System.out.println("Giant Barcode: " + day4.giantBarcode(is));
        }
    }

}
