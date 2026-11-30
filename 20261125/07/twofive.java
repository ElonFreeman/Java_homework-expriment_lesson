public class twofive {
    public static long factorial(int n) {
        assert n>=0 : "m must >=0,current value is:" + n;

        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main() {
        System.out.println("5! = " + factorial(5));
        System.out.println("-1! = " + factorial(-1));
    }
}
