public class sync_thread {
    static class thread1 extends Thread {
        @Override
        public void run() {
            for (int i=0;i<10;i++) {
                System.out.println(getName()+':'+i);
                try {Thread.sleep(500);}
                catch (InterruptedException e) {}
            }
        }
    }
    static class thread2 implements Runnable {
        @Override
        public void run() {
            for (int i=0;i<10;i++) {
                System.out.println(Thread.currentThread().getName()+':'+i);
                try {Thread.sleep(500);}
                catch (InterruptedException e) {}
            }
        }
    }

    
}
