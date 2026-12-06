package waff.aoc2026.day5.buttons;

public abstract class Button {

    public String press(String input) {
        return sanitize(apply(input));
    }

    //Dump leading zeroes.
    private String sanitize(String rawOutput) {
        long asValue = Long.parseLong(rawOutput);
        return Long.toString(asValue);
    }

    public abstract String apply(String input);
}
