package waff.aoc2026.day5;

import waff.aoc2026.day5.buttons.Button;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FancyMicrowave {

    private final List<Button> buttons;

    public FancyMicrowave(List<Button> buttons) {
        this.buttons = buttons;
    }

    public List<Button> getButtons() {
        return new ArrayList<>(buttons);
    }

    public long pushButtons(List<Button> pressOrder) {
        String current = "0";
        for (Button button : pressOrder) {
            String candidate = button.press(current);
            if (candidate.length() <= 4) {
                current = candidate;
            }
        }
        return Long.parseLong(current);
    }

}
