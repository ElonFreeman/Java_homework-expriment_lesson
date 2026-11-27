package string_ex;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class four {
    

public class ExtractNumbers {

    public static void main(String[] args) {
        String text = "订单ORD20261001003，金额1299.00元，单价89.5元，数量1；PI=3.14，折扣0.85，编号A88B99";

        // The regex matches sequences of digits, with an optional decimal part.
        // A negative lookbehind is used to ensure no letter (like the 'B' in A88B99) is immediately before the match.
        Pattern pattern = Pattern.compile("(?<![A-Za-z])\\d+(\\.\\d+)?");
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}
}
