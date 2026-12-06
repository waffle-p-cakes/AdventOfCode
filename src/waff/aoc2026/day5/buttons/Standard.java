package waff.aoc2026.day5.buttons;

public class Standard extends Button {

    private final String value;

    public Standard(String value) {
        this.value = value;
    }

    public String apply(String input) {
        return input + value;
    }
}
