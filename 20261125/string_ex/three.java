package string_ex;

public class three {
    public class IdCardValidator {

    public static void main(String[] args) {
        String[] idCardArray = {
                "11010119950815245X",
                "310101198803201234",
                "440106200211053467",
                "51010719900718912X",
                "120102199909224561",
                "110101198513052233",
                "330102201002305678",
                "21010319760512789",
                "61010419920415889Y",
                "320106199706084321"
        };

        String regex = "^[1-9]\\d{5}(18|19|20)\\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\\d|3[01])\\d{3}[\\dX]$";

        for (String idCard : idCardArray) {
            boolean valid = idCard.matches(regex);
            if (valid) {
                String year = idCard.substring(6, 10);
                String month = idCard.substring(10, 12);
                String day = idCard.substring(12, 14);
                valid = isRealDate(year, month, day);
            }
            System.out.println(idCard + "\t【" + (valid ? "valid" : "invalid") + "】");
        }
    }

    private static boolean isRealDate(String year, String month, String day) {
        int y = Integer.parseInt(year);
        int m = Integer.parseInt(month);
        int d = Integer.parseInt(day);

        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (isLeapYear(y)) {
            daysInMonth[1] = 29;
        }
        return d >= 1 && d <= daysInMonth[m - 1];
    }

    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
}
}
