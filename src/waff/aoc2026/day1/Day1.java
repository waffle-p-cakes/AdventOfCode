package waff.aoc2026.day1;

import java.io.InputStream;
import java.util.*;

public class Day1 {

    private Map<Integer, Integer> counter;

    public Day1() {
        counter = new HashMap<>();
    }

    public void process(InputStream is) {
        Scanner scanner = new Scanner(is);
        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            Integer key = Integer.parseInt(line);
            Integer count = counter.computeIfAbsent(key, (k) -> 0);
            count++;
            counter.put(key, count);
        }
    }

    public long threeMostCommonProduct() {
        List<CountingPair> list = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : counter.entrySet()) {
            CountingPair next = new CountingPair(entry.getKey(), entry.getValue());
            list.add(next);
        }
        list.sort(Comparator.reverseOrder());
        return (long) list.get(0).getId() * list.get(1).getId() * list.get(2).getId();
    }

    public long threeLeastCommonProduct() {
        List<CountingPair> list = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : counter.entrySet()) {
            CountingPair next = new CountingPair(entry.getKey(), entry.getValue());
            list.add(next);
        }
        list.sort(CountingPair::compareTo);
        return (long) list.get(0).getId() * list.get(1).getId() * list.get(2).getId();
    }
}
