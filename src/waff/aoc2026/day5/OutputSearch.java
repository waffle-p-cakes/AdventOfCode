package waff.aoc2026.day5;

import waff.aoc2026.day5.buttons.Button;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static java.util.Arrays.asList;
import static java.util.Collections.singletonList;

public class OutputSearch {

    public static Set<Long> findThreeButtonOutputs(FancyMicrowave fancyMicrowave) {
        List<Button> buttons = fancyMicrowave.getButtons();
        Set<List<Button>> pressSets = new HashSet<>();
        Set<Long> possibleOutputs = new HashSet<>();
        for (Button button : buttons) {
            pressSets.add(singletonList(button));
            for (Button button2 : buttons) {
                pressSets.add(asList(button, button2));
                for (Button button3 : buttons) {
                    pressSets.add(asList(button, button2, button3));
                }
            }
        }
        for (List<Button> buttonPresses : pressSets) {
            long output = fancyMicrowave.pushButtons(buttonPresses);
            possibleOutputs.add(output);
        }
        return possibleOutputs;
    }
}
