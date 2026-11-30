// Payment callback interface
interface PayCallback {
    void onSuccess(String orderId, double amount);
    void onFailure(String orderId, String reason);
}

// Payable interface
interface Payable {
    boolean pay(String orderId, double amount, PayCallback callback);
    String getPayType();
}

// Notifiable interface
interface Notifiable {
    void notify(String message);
    String getChannel();
}

// Abstract payment service class
abstract class AbstractPayService implements Payable {
    // Static field to track the total number of successful global payments
    protected static int totalCount = 0;

    // Print log (static method)
    public static void log(String msg) {
        System.out.println("[LOG] " + msg);
    }

    // Template method (final, cannot be overridden by subclasses)
    public final boolean templatePay(String orderId, double amount, PayCallback callback) {
        log("Start payment: " + orderId);
        // Validate amount
        if (amount <= 0) {
            callback.onFailure(orderId, "Invalid amount");
            return false;
        }
        // Call abstract method doPay()
        boolean ok = doPay(amount);
        // If successful, totalCount++
        if (ok) {
            totalCount++;
            callback.onSuccess(orderId, amount);
        } else {
            callback.onFailure(orderId, "Payment failed");
        }
        return ok;
    }

    // Abstract method, to be implemented by subclasses for specific payment logic
    protected abstract boolean doPay(double amount);

    // Get the total number of successful global payments
    public static int getTotalCount() {
        return totalCount;
    }
}

// Alipay payment service class
class AliPayService extends AbstractPayService implements Notifiable {

    @Override
    protected boolean doPay(double amount) {
        // Override abstract method doPay(), return true
        return true;
    }

    @Override
    public boolean pay(String orderId, double amount, PayCallback callback) {
        // Override pay(), call and return templatePay's result
        return templatePay(orderId, amount, callback);
    }

    @Override
    public String getPayType() {
        // Override getPayType() to return "ALIPAY"
        return "ALIPAY";
    }

    @Override
    public void notify(String message) {
        // Override notify() to output "[SMS Notification] " + message
        System.out.println("[SMS Notification] " + message);
    }

    @Override
    public String getChannel() {
        // Override getChannel() to return "SMS"
        return "SMS";
    }
}

// WeChat Pay service class
class WechatPayService extends AbstractPayService implements Notifiable {

    @Override
    protected boolean doPay(double amount) {
        // Override doPay(): if amount > 1000 return false (simulate limit failure), otherwise return true
        return amount <= 1000;
    }

    @Override
    public boolean pay(String orderId, double amount, PayCallback callback) {
        // Override pay(), call and return templatePay's result
        return templatePay(orderId, amount, callback);
    }

    @Override
    public String getPayType() {
        // Override getPayType() to return "WeChat"
        return "WeChat";
    }

    @Override
    public void notify(String message) {
        // Override notify() to output "[EMAIL Notification] " + message
        System.out.println("[EMAIL Notification] " + message);
    }

    @Override
    public String getChannel() {
        // Override getChannel() to return "EMAIL"
        return "EMAIL";
    }
}

public class PayTest {
    public static void main(String[] args) {
        // 1. Create an anonymous inner class of PayCallback as the callback
        PayCallback callback = new PayCallback() {
            @Override
            public void onSuccess(String orderId, double amount) {
                System.out.println("Payment successful: order=" + orderId + ", amount=" + amount);
            }

            @Override
            public void onFailure(String orderId, String reason) {
                System.out.println("Payment failed: order=" + orderId + ", reason=" + reason);
            }
        };

        // 2. Initiate one payment each with AliPayService and WechatPayService
        AliPayService aliPay = new AliPayService();
        WechatPayService wechatPay = new WechatPayService();

        // Initiate Alipay payment (expected success)
        boolean aliResult = aliPay.pay("A001", 100.0, callback);

        // 3. After successful payment, send notification via Notifiable interface
        if (aliResult) {
            aliPay.notify("Order A001 payment successful, amount 100.0");
        }

        // Initiate WeChat payment (amount 2000, expected to trigger limit failure)
        boolean wechatResult = wechatPay.pay("W001", 2000.0, callback);
        if (wechatResult) {
            wechatPay.notify("Order W001 payment successful, amount 2000.0");
        }

        // 4. Finally print the total number of successful global payments
        System.out.println("Total successful global payments: " + AbstractPayService.getTotalCount());
    }
}