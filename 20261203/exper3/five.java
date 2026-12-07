public class five {
         public static class InsufficientBalanceException extends Exception {
        public InsufficientBalanceException(String message) {
            super(message);
        }
    }

     public static class BankAccount {
        private double balance = 1000;

        public void withDraw(double money) throws InsufficientBalanceException {
            if (money <= 0) {
                throw new IllegalArgumentException("Withdrawal amount must be greater than 0");
            }
            if (money > balance) {
                throw new InsufficientBalanceException("Insufficient balance, withdrawal failed");
            }
            balance -= money;
            System.out.println("Withdrawal successful: " + money);
        }
    }

    public class Main5 {
        public static void main(String[] args) {
            BankAccount account = new BankAccount();

            try {
                account.withDraw(500);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            try {
                account.withDraw(2000);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            try {
                account.withDraw(-100);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
