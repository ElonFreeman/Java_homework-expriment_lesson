public class two {
         public static class Product {
        protected String name;
        protected double price;

        public Product(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public void showInfo() {
            System.out.println("Product Name: " + name);
            System.out.println("Product Price: " + price + " Yuan");
        }

        public final void showShopName() {
            System.out.println("Education Supermarket");
        }
    }

     public static class DiscountProduct extends Product {
        protected double price;

        public DiscountProduct(String name, double oldPrice, double price) {
            super(name, oldPrice);
            this.price = price;
        }

        @Override
        public void showInfo() {
            super.showInfo();
            System.out.println("Discount Price: " + price + " Yuan");
        }
    }

    public class Main2 {
        public static void main(String[] args) {
            Product p = new Product("Java Programming", 99.00);
            DiscountProduct dp = new DiscountProduct("Java Programming", 99.00, 79.00);
            dp.showShopName();
            dp.showInfo();
        }
    }
}
