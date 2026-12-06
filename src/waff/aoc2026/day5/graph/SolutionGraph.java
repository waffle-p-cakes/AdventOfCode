package waff.aoc2026.day5.graph;

import waff.aoc2026.day5.FancyMicrowave;
import waff.aoc2026.day5.buttons.Button;

import java.util.*;


/**
 * Okay this isn't really a graph, but I didn't need to keep track of the actual solutions.
 *
 * This thing just treats the nodes as open/closed based on whether they've been searched and
 * throws away all the edges because we don't care how the solution was reached.
 */
public class SolutionGraph {

    public static Long findSolutions(FancyMicrowave fancyMicrowave) {
        List<Button> buttons = fancyMicrowave.getButtons();
        List<SolutionNode> openSet = new ArrayList<>();
        Set<SolutionNode> closedSet = new HashSet<>();

        openSet.add(new SolutionNode("0"));

        while (!openSet.isEmpty()) {
            SolutionNode current = openSet.removeFirst();
            closedSet.add(current);
            Set<SolutionNode> candidates = current.findNext(buttons);
            for (SolutionNode candidate : candidates) {
                if (!closedSet.contains(candidate)) {
                    openSet.add(candidate);
                }
            }
        }

        return closedSet.stream().mapToLong(SolutionNode::asLong).sum();
    }
}
