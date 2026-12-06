package waff.aoc2026.day4;

import java.util.Arrays;

public class Barcode {

    private final String rawBarcode;

    public Barcode(String rawBarcode) {
        this.rawBarcode = rawBarcode;
    }

    public long minimumPattern() {
        for (int patternLength = 1; patternLength <= rawBarcode.length(); patternLength++) {
            if (test(patternLength)) {
                return patternLength;
            }
        }
        throw new IllegalStateException("This shouldn't happen.");
    }

    private boolean test(int patternLength) {
        char[] candidate = new char[patternLength];
        Arrays.fill(candidate, '?');
        for (int counter = 0; counter < rawBarcode.length(); counter++) {
            int patternIndex = counter % candidate.length;
            char candidateCharacter = candidate[patternIndex];
            char barcodeChar = rawBarcode.charAt(counter);
            if (candidateCharacter != barcodeChar &&
                    candidateCharacter != '?' &&
                    barcodeChar != '?') {
                return false;
            } else if (candidate[patternIndex] == '?') {
                candidate[counter % candidate.length] = rawBarcode.charAt(counter);
            }
        }
        return true;
    }
}
