public class threads {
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

    public static void main(String[] args) {
        Thread th1=new thread1();
        Thread th2=new thread1();
        th1.start();
        th2.start();

        Thread th3=new Thread(new thread2());
        Thread th4=new Thread(new thread2());
        th3.start();
        th4.start();
    }
}
