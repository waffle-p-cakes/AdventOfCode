package waff.aoc2026.day5;

import org.junit.jupiter.api.Test;
import waff.aoc2026.day5.buttons.Button;
import waff.aoc2026.day5.graph.SolutionGraph;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day5Test {

    @Test
    public void testParsing() throws Exception {
        try (InputStream is = Day5Test.class.getResourceAsStream("resources/test1.txt")) {
            FancyMicrowave testMicrowave = ButtonParser.parse(is);
            assertEquals(6, testMicrowave.getButtons().size());
        }
    }

    @Test
    public void testPressButtons() throws Exception {
        try (InputStream is = Day5Test.class.getResourceAsStream("resources/test1.txt")) {
            FancyMicrowave testMicrowave = ButtonParser.parse(is);
            List<Button> buttons = testMicrowave.getButtons();

            assertEquals(40,
                    testMicrowave.pushButtons(Arrays.asList(buttons.get(0), buttons.get(1), buttons.get(2))));
        }
    }

    @Test
    public void test3ButtonOutputSearch() throws Exception {
        try (InputStream is = Day5Test.class.getResourceAsStream("resources/test1.txt")) {
            FancyMicrowave testMicrowave = ButtonParser.parse(is);
            Set<Long> allOutputs = OutputSearch.findThreeButtonOutputs(testMicrowave);
            assertEquals(4268L, allOutputs.stream().mapToLong(Long::longValue).sum());
        }
    }

    @Test
    public void testExhaustiveOutputSearch() throws Exception {
        try (InputStream is = Day5Test.class.getResourceAsStream("resources/test1.txt")) {
            FancyMicrowave testMicrowave = ButtonParser.parse(is);
            assertEquals(35332647L, SolutionGraph.findSolutions(testMicrowave));
        }
    }
}
