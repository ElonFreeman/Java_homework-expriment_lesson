import java.util.*;

public class genericstwo {
    static class Product {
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
    static class OrderItem {
        Product prd;
        int quanity;

        public OrderItem(int quanity,Product prd) {
            this.quanity=quanity;
            this.prd=prd;
        }        
        double getSubtotal() {
            return quanity*prd.price;
        }
    }
    static class Order {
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
            List<Product> listofproduct=new ArrayList<>();
            listofproduct.add(new Product("001", "B747", 10));
            listofproduct.add(new Product("002", "A330", 76));
            listofproduct.add(new Product("003", "B777", 22));
            listofproduct.add(new Product("004", "A350", 45));

            List<OrderItem> listofitem=new ArrayList<>();
            listofitem.add(new OrderItem(2,listofproduct.get(0)));
            listofitem.add(new OrderItem(1,listofproduct.get(1)));
            listofitem.add(new OrderItem(3,listofproduct.get(2)));
            listofitem.add(new OrderItem(4,listofproduct.get(3)));

            Order order=new Order("001");
            order.addItem(listofitem.get(0));
            order.addItem(listofitem.get(1));
            order.addItem(listofitem.get(2));
            order.addItem(listofitem.get(3));
            System.out.println(order.gettotalAmount());
        }
    }
}
