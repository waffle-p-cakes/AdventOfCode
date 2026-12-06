package waff.aoc2026.day6;

import java.io.InputStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Driver {

    static void main(String[] args) throws Exception {
        try (InputStream is = Driver.class.getResourceAsStream("resources/input.txt")) {
            Grid grid = GridParser.loadGrid(is);
            Integer center = GridWalker.findCenter(grid);
            System.out.println("Center light: " + center);

            PlacedLight one = new PlacedLight(1, 47, 30);
            PlacedLight two = new PlacedLight(2, 29, 59);
            PlacedLight three = new PlacedLight(3, 56, 35);

            Pair location = GridWalker.iterativeTriangulation(2026, grid, Arrays.asList(one, two, three));
            System.out.println("2026 located at: " + location.getA() + "," + location.getB());
        }
    }
}
