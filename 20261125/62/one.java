public class one{
    interface calculator{
        static int add(int a,int b){
            check(a, b);
            return a+b;
        }
        static int substract(int a,int b){
            check(a, b);
            return a-b;
        }
        private static boolean check(int a,int b){
            if(a>0 && b>0){
                return true;
            }
            else{
                throw new IllegalArgumentException("para must bigger than zero");
            }
        }
        abstract int calculate(int a,int b);
    }

    static class mycalculator implements calculator{
        int a,b;
        mycalculator(int a,int b){
            this.a=a;
            this.b=b;
        }
        public int calculate(int a,int b){
            return a*b;
        }
    }

    static class test{
        public void main(String args[]){
            int a=3,b=6;
            mycalculator mycl = new mycalculator(0,0);
            System.out.println(mycl.calculate(a,b));
            System.out.println(calculator.add(a,b));
            System.out.println(calculator.substract(a,b));
        }
    }
}