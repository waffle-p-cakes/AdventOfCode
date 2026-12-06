package waff.aoc2026.day2;

public enum Waypoint {
    r(0),
    o(1),
    y(2),
    g(3),
    b(4),
    v(5);

    private int ordinal;

    private Waypoint(int ordinal){
        this.ordinal = ordinal;
    }

    public int distance(Waypoint rhs) {
        int span = rhs.ordinal - this.ordinal;
        if (span <= 0) {
            span += 6;
        }
        return span;
    }

    public static Waypoint ofCharCode(int charCode) {
        return switch (charCode) {
            case 'r' -> r;
            case 'o' -> o;
            case 'y' -> y;
            case 'g' -> g;
            case 'b' -> b;
            case 'v' -> v;
            default -> throw new RuntimeException("Huh?");
        };
    }
}
