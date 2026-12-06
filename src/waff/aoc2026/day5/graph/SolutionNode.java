package waff.aoc2026.day5.graph;

import lombok.Data;
import waff.aoc2026.day5.buttons.Button;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
public class SolutionNode {

    private String value;

    public SolutionNode(String value) {
        this.value = value;
    }

    public Set<SolutionNode> findNext(List<Button> buttons) {
        Set<SolutionNode> possible = new HashSet<>();
        for (Button button : buttons) {
            String candidate = button.press(value);
            if (candidate.length() < 5) {
                possible.add(new SolutionNode(candidate));
            }
        }
        return possible;
    }

    public Long asLong() {
        return Long.parseLong(value);
    }
}
