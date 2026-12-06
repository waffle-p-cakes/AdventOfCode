package waff.aoc2026.day1;

import lombok.Getter;

public class CountingPair implements Comparable<Object> {

    @Getter
    private int id;
    @Getter
    private int count;

    public CountingPair(Integer id, Integer count) {
        this.id = id;
        this.count = count;
    }

    public int compareTo(CountingPair rhs) {
        return this.count - rhs.count;
    }

    @Override
    public int compareTo(Object o) {
        if (!CountingPair.class.isAssignableFrom(o.getClass())) {
            throw new IllegalArgumentException("No.");
        }
        CountingPair rhs = (CountingPair) o;
        return this.count - rhs.count;
    }
}
