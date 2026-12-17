import java.util.*;

public class genericstwo {
    class Product {
        String id;
        String name;
        double price;

        public Product(String id,String name,int price) {
            this.id=id;
            this.name=name;
            this.price=price;
        }

        String getid() {
            return id;
        }
        String name() {
            return name;
        }
        double getprice() {
            return price;
        }
    }
    class OrderItem {
        Product prd;
        int quanity;

        double getSubtotal() {
            return quanity*prd.price;
        }
    }
    class Order {
        String orderid;
        List<OrderItem> Items;

        Order(String orderid) {
            this.orderid=orderid;
            this.Items=new ArrayList<>();
        }
        void addItem(OrderItem item) {
            Items.add(item);
        }
        double gettotalAmount() {
            double sum=0;
            for(OrderItem traverse : Items) {
                sum+=traverse.getSubtotal();
            }
            return sum;
        }
    }

    public class ShoppingTest {
        public static void main(String[] args) {
            
        }
    }
}
