package waff.aoc2026.day6;

import java.io.InputStream;
import java.util.Scanner;
import java.util.StringTokenizer;

public class GridParser {

    public static Grid loadGrid(InputStream is) {
        Scanner scanner = new Scanner(is);
        Grid grid = new Grid();
        while(scanner.hasNext()) {
            String nextLine = scanner.nextLine();
            StringTokenizer tokenizer = new StringTokenizer(nextLine, "-,");
            Integer lightName = Integer.parseInt(tokenizer.nextToken());
            int tokens = tokenizer.countTokens();
            Integer[] neighbors = new Integer[tokens];
            for (int i = 0; i < tokens; i++) {
                neighbors[i] = Integer.parseInt(tokenizer.nextToken());
            }

            grid.addLight(lightName, neighbors);
        }

        return grid;
    }
}
