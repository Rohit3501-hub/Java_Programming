package MultiThreading;

class MyThread1 extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("i = " + i);
            try {
                Thread.sleep(2000);
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }

}

class MyThread2 implements Runnable {
    @Override
    public void run() {
        for (int j = 11; j <= 20; j++) {
            System.out.println("j = " + j);
            try {
                Thread.sleep(2000);
            }catch (InterruptedException ex){
                System.out.println(ex);
            }
        }
    }
}


public class OneToTen {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
        MyThread t2 = new MyThread();
        // we are wrapping a Runnable obeject into a thread objeects.
        Thread thread = new Thread(t2);
        thread.start();

    }
}
