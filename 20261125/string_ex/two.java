package string_ex;

public class two {
    public static void main(String[] args) {
        
        String[] orders = {
            "OrderID:ORD20261001001,Customer:ZhangSan,Product:MechanicalKeyboard,Qty:1,Price:299.00,Amount:299.00,Time:2026-10-01 08:20:15,Status:Paid",
            "OrderID:ORD20261001002,Customer:LiSi,Product:WirelessMouse,Qty:2,Price:89.00,Amount:178.00,Time:2026-10-01 09:10:32,Status:Pending",
            "OrderID:ORD20261001003,Customer:WangWu,Product:27inchMonitor,Qty:1,Price:1299.00,Amount:1299.00,Time:2026-10-01 10:05:47,Status:Completed",
            "OrderID:ORD20261001004,Customer:ZhaoLiu,Product:RAM,Qty:2,Price:155.00,Amount:310.00,Time:2026-10-01 10:42:11,Status:Paid",
            "OrderID:ORD20261001005,Customer:SunQi,Product:SSD1TB,Qty:1,Price:349.00,Amount:349.00,Time:2026-10-01 11:18:56,Status:Cancelled",
            "OrderID:ORD20261001006,Customer:ZhouBa,Product:PCcase,Qty:1,Price:199.00,Amount:199.00,Time:2026-10-01 14:33:22,Status:Pending",
            "OrderID:ORD20261001007,Customer:WuJiu,Product:CPUCooler,Qty:1,Price:129.00,Amount:129.00,Time:2026-10-01 15:01:49,Status:Completed",
            "OrderID:ORD20261001008,Customer:ZhengShi,Product:HDMICable,Qty:3,Price:29.00,Amount:87.00,Time:2026-10-01 15:46:03,Status:Paid",
            "OrderID:ORD20261001009,Customer:ChenMing,Product:LaptopStand,Qty:1,Price:79.00,Amount:79.00,Time:2026-10-01 16:21:37,Status:Pending",
            "OrderID:ORD20261001010,Customer:LinXiao,Product:USBHub,Qty:1,Price:149.00,Amount:149.00,Time:2026-10-01 17:05:28,Status:Completed"
        };

        int completedCount = 0;          // Number of completed orders
        double totalSales = 0.0;         // Total sales of completed orders

        // Iterate through each order record
        for (String order : orders) {
            // Split the string by English comma
            String[] parts = order.split(",");

            // Variables to store extracted data
            String productName = "";
            double orderAmount = 0.0;
            String status = "";

            // Iterate through each attribute field after splitting
            for (String part : parts) {
                // Check and extract product name
                if (part.startsWith("Product:")) {
                    productName = part.substring(8); // Length of "Product:" is 8
                } 
                // Check and extract order amount
                else if (part.startsWith("Amount:")) {
                    // Extract amount part and convert to double
                    String amountStr = part.substring(7); 
                    orderAmount = Double.parseDouble(amountStr);
                } 
                // Check and extract order status
                else if (part.startsWith("Status:")) {
                    status = part.substring(7);
                }
            }

            // If status is "Completed", output and accumulate
            if ("Completed".equals(status)) {
                // Formatted output, keep two decimal places
                System.out.printf("Product: %s, Order Amount: %.2f\n", productName, orderAmount);
                completedCount++;
                totalSales += orderAmount;
            }
        }

        // Output final statistics
        System.out.println("\nCompleted Order Count: " + completedCount);
        System.out.printf("Total Sales of Completed Orders: %.2f\n", totalSales);
    }
}