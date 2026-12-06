package waff.aoc2026.day6;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day6Test {

    @Test
    public void testGridCorners() throws Exception {
        try (InputStream is = Day6Test.class.getResourceAsStream("resources/test1.txt")) {
            Grid grid = GridParser.loadGrid(is);
            Set<Integer> corners = grid.findCorners();
            assertEquals(4, corners.size());
        }
    }

    @Test
    public void testGridCenter() throws Exception {
        try (InputStream is = Day6Test.class.getResourceAsStream("resources/test1.txt")) {
            Grid grid = GridParser.loadGrid(is);
            Integer center = GridWalker.findCenter(grid);
            assertEquals(6, center);
        }
    }

    @Test
    public void testPathsCalculator() throws Exception {
        try (InputStream is = Day6Test.class.getResourceAsStream("resources/input.txt")) {
            Grid grid = GridParser.loadGrid(is);
            List<Integer> path = GridWalker.shortestPath(1, 3, grid);
            //47,30 and 56,35 should be (9 + 5 + 1) = 15
            assertEquals(15, path.size());
        }
    }

    @Test
    public void testPathsCalculator2() throws Exception {
        try (InputStream is = Day6Test.class.getResourceAsStream("resources/input.txt")) {
            Grid grid = GridParser.loadGrid(is);
            List<Integer> path = GridWalker.shortestPath(1, 2, grid);
            //47,30 and 29,59 should be (18+29+1) = 48
            assertEquals(48, path.size());
        }
    }

    @Test
    public void testTriangulate() throws Exception {
        try (InputStream is = Day6Test.class.getResourceAsStream("resources/test1.txt")) {
            Grid grid = GridParser.loadGrid(is);

            PlacedLight one = new PlacedLight(1, 11, 20);
            PlacedLight two = new PlacedLight(2, 10, 22);
            PlacedLight three = new PlacedLight(3, 12, 20);

            Set<Pair> locations = GridWalker.triangulate(7, grid, Arrays.asList(one, two, three));
            //47,30 and 29,59 should be (19*30) = 570
            assertEquals(1, locations.size());
            Pair location = locations.stream().findFirst().orElseThrow();
            assertEquals(new Pair(12, 22), location);
        }
    }

    @Test
    public void testTriangulate2() throws Exception {
        try (InputStream is = Day6Test.class.getResourceAsStream("resources/input.txt")) {
            Grid grid = GridParser.loadGrid(is);

            PlacedLight one = new PlacedLight(1, 47, 30);
            PlacedLight two = new PlacedLight(2, 29, 59);
            PlacedLight three = new PlacedLight(3, 56, 35);

            Set<Pair> locations = GridWalker.triangulate(1049, grid, Arrays.asList(one, two, three));
            //47,30 and 29,59 should be (19*30) = 570
            assertEquals(1, locations.size());
            Pair location = locations.stream().findFirst().orElseThrow();
            assertEquals(new Pair(60, 49), location);
        }
    }
}
