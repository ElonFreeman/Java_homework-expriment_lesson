public class TimingTask {

    static final long START=System.currentTimeMillis();

    public static class TaskOne extends Thread {
        @Override
        public void run() {

            for(int i=0;i<10;i++) {
                System.out.printf("[Task1-%d] t=%4dms%n", i, System.currentTimeMillis() - START);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
    public static class TaskTwo implements Runnable {
        @Override
        public void run() {

            for (int i = 0; i < 10; i++) {
                System.out.printf("[Task2-%d] t=%4dms%n", i, System.currentTimeMillis() - START);
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            
        }
    }
    
        public static void main(String args[]) {
            Thread ts1=new TaskOne();
            Thread ts2=new Thread(new TaskTwo(),"tasktwo");

            ts1.start();
            ts2.start();
        }
}
