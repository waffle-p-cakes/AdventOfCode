package waff.aoc2026.day3;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.util.Set;

public class Day3Test {

    @Test
    public void test1() throws Exception {
        try (InputStream is = Day3Test.class.getResourceAsStream("resources/test1.txt")) {
            Forest forest = new Forest();
            forest.parseTrees(is);
            Set<TreeSquare> squares = forest.findSquares();
            Assertions.assertEquals(1, squares.size());
        }
    }

    @Test
    public void test2() throws Exception {
        try (InputStream is = Day3Test.class.getResourceAsStream("resources/test2.txt")) {
            Forest forest = new Forest();
            forest.parseTrees(is);
            Set<TreeSquare> squares = forest.findSquares();
            Assertions.assertEquals(2, squares.size());
        }
    }

    @Test
    public void test3() throws Exception {
        try (InputStream is = Day3Test.class.getResourceAsStream("resources/test3.txt")) {
            Forest forest = new Forest();
            forest.parseTrees(is);
            Set<TreeSquare> squares = forest.findSquares();
            Assertions.assertEquals(30, squares.size());
        }
    }

    @Test
    public void testSkew1() throws Exception {
        try (InputStream is = Day3Test.class.getResourceAsStream("resources/skewTest1.txt")) {
            Forest forest = new Forest();
            forest.parseTrees(is);
            Set<TreeSquare> squares = forest.findSkewSquares();
            Assertions.assertEquals(1, squares.size());
        }
    }

    @Test
    public void testSkew2() throws Exception {
        try (InputStream is = Day3Test.class.getResourceAsStream("resources/skewTest2.txt")) {
            Forest forest = new Forest();
            forest.parseTrees(is);
            Set<TreeSquare> squares = forest.findSkewSquares();
            Assertions.assertEquals(5, squares.size());
        }
    }

    @Test
    public void testSkew3() throws Exception {
        try (InputStream is = Day3Test.class.getResourceAsStream("resources/skewTest3.txt")) {
            Forest forest = new Forest();
            forest.parseTrees(is);
            Set<TreeSquare> squares = forest.findSkewSquares();
            Assertions.assertEquals(196, squares.size());
        }
    }
}
