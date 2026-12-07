public class four {
        interface Payment {
        void pay(double money);
    }

     public static class BankCard implements Payment {
        @Override
        public void pay(double money) {
            System.out.println("Paid by Bank Card: " + money + " Yuan");
        }
    }

     public static class MobilePay implements Payment {
        @Override
        public void pay(double money) {
            System.out.println("Paid by Mobile Pay: " + money + " Yuan");
        }
    }

     public static class Cashier {
        public void checkout(Payment payment, double money) {
            payment.pay(money);
        }
    }

    public class Main4 {
        public static void main(String[] args) {
            Cashier cashier = new Cashier();
            Payment bankCard = new BankCard();
            Payment mobilePay = new MobilePay();

            cashier.checkout(bankCard, 500);
            cashier.checkout(mobilePay, 12.50);
            cashier.checkout(bankCard, 1000);
            cashier.checkout(mobilePay, 16.48);
        }
    }
}
