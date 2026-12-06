package waff.aoc2026.day5.buttons;

public class Transpose extends Button {

    private final char from;
    private final char to;

    public Transpose(char from, char to) {
        this.from = from;
        this.to = to;
    }

    public String apply(String input) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == from) {
                sb.append(to);
            } else {
                sb.append(input.charAt(i));
            }
        }
        return sb.toString();
    }
}
