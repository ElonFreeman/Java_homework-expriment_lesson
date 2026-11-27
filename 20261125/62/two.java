public class two {
    interface paycallback{
        abstract void onsucess();
        abstract void onfailure();
    }
    interface payable extends paycallback{
        abstract boolean pay(String orderId, double amount, paycallback callback);
        abstract String getpaytype();
    }
    interface notifiable{
        abstract void notify(String message);
        abstract String getchannel();
    }
    abstract class abpayservice{
        int totalcount;
        
    }

    
}

