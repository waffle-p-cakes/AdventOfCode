package waff.aoc2026.day5;

import waff.aoc2026.day5.buttons.*;

import java.io.InputStream;
import java.util.*;

public class ButtonParser {

    public static FancyMicrowave parse(InputStream inputStream) {
        Scanner scanner = new Scanner(inputStream);
        String line = scanner.nextLine();
        StringTokenizer tokenizer = new StringTokenizer(line);
        List<Button> buttons = new ArrayList<>();
        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            String bracketless = token.substring(1,token.length()-1);
            if ("oct".equals(bracketless)) {
                buttons.add(new Octal());
            } else if ("bksp".equals(bracketless)) {
                buttons.add(new Backspace());
            } else if (bracketless.contains("*")) {
                buttons.add(new Multiply(bracketless.substring(1)));
            } else if (bracketless.contains("/")) {
                buttons.add(new Divide(bracketless.substring(1)));
            } else if (bracketless.contains("->")) {
                buttons.add(new Transpose(bracketless.charAt(0), bracketless.charAt(3)));
            } else {
                buttons.add(new Standard(bracketless));
            }
        }
        return new FancyMicrowave(buttons);
    }
}
