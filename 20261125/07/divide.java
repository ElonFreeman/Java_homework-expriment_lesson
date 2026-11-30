public class divide {
    public static int divider(int a,int b) {
        try{
            return a/b;
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
            return 0;
        } finally {
            System.out.println("over normally");
        }
        
    }

    public static void main() {
        System.out.println(divider(10, 5));
        System.out.println(divider(10, 0));
    }
}
