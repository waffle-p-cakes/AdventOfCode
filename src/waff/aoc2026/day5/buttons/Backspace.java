package waff.aoc2026.day5.buttons;

public class Backspace extends Button {

    public String apply(String input) {
        if (input.length() == 1) {
            return "0";
        } else {
            return input.substring(0, input.length()-1);
        }
    }

}
