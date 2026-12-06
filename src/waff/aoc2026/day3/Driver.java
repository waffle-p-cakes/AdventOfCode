package waff.aoc2026.day3;

import java.io.InputStream;
import java.util.Set;

public class Driver {

    static void main(String[] args) throws Exception {
        try (InputStream is = Driver.class.getResourceAsStream("input.txt")) {
            Forest forest = new Forest();
            forest.parseTrees(is);
            Set<TreeSquare> squares = forest.findSquares();
            System.out.println(squares.size());
            Set<TreeSquare> skewSquares = forest.findSkewSquares();
            System.out.println(skewSquares.size());
        }
    }
}
