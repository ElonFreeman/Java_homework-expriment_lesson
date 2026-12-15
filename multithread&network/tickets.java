public class tickets {
    public static int ticketnum=20;

    public static class Windows implements Runnable {
         String winname;
        Windows(String winname) {
            this.winname=winname;
        }

        public static synchronized boolean sellticket(String winname) {
            if(ticketnum<=0) {
                return false;
            } else {
                System.out.println(winname+" soldout "+ticketnum+" remaining "+(ticketnum-1));
                ticketnum--;
                return true;
            }
        }
        

        @Override
        public void run() {
            while(sellticket(winname)) {
               try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
    

    public static void main(String args[]) {
        Thread w1=new Thread(new Windows("win1"),"win1");
        Thread w2=new Thread(new Windows("win2"),"win2");
        Thread w3=new Thread(new Windows("win3"),"win3");

        w1.start();
        w2.start();
        w3.start();
    }
}
