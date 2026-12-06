package waff.aoc2026.day5.buttons;

public class Octal extends Button {

    public Octal() {

    }

    public String apply(String input) {
        long asValue = Long.parseLong(input);
        return Long.toOctalString(asValue);
    }
}
