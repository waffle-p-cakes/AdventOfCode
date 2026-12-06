package waff.aoc2026.day4;

import java.io.InputStream;
import java.util.Scanner;

public class Day4 {

    public long totalInstructions(InputStream is) {
        long total = 0;
        Scanner scanner = new Scanner(is);
        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            Barcode barcode = new Barcode(line);
            total += barcode.minimumPattern();
        }
        return total;
    }

    public long giantBarcode(InputStream is) {
        Scanner scanner = new Scanner(is);
        StringBuilder sb = new StringBuilder();
        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            sb.append(line);
        }
        Barcode barcode = new Barcode(sb.toString());
        return barcode.minimumPattern();
    }
}
