package waff.aoc2026.day5;

import waff.aoc2026.day5.graph.SolutionGraph;

import java.io.IOException;
import java.io.InputStream;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Driver {

    static void main(String[] args) throws IOException {
        try (InputStream is = Driver.class.getResourceAsStream("resources/input.txt")) {
            FancyMicrowave fancyMicrowave = ButtonParser.parse(is);
            Set<Long> allOutputs = OutputSearch.findThreeButtonOutputs(fancyMicrowave);
            System.out.println("Sum of 3 button combos: " + allOutputs.stream().mapToLong(Long::longValue).sum());

            System.out.println("Exhaustive search: " + SolutionGraph.findSolutions(fancyMicrowave));
        }
    }
}
