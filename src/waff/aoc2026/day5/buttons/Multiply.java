package waff.aoc2026.day5.buttons;

public class Multiply extends Button {

    private final long value;

    public Multiply(String value) {
        this.value = Long.parseLong(value);
    }

    public String apply(String input) {
        long asValue = Long.parseLong(input);
        long nextValue = asValue * value;
        return Long.toString(nextValue);
    }
}