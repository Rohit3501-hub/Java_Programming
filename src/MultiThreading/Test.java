
package MultiThreading;

class MyThread extends Thread {
    MyThread mt2;

    public void setMt2(MyThread mt2) {
        this.mt2 = mt2;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("i = " + i);

            try {
                Thread.sleep(2000);

                if (i == 5) {
                    mt2.join();
                }

            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

class Myyhread2 extends Thread {
    @Override
    public void run() {
        for (int j = 11; j <= 20; j++) {
            System.out.println("j = " + j);
        }

        try {
            Thread.sleep(2000);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}

public class Test {
    public static void main(String[] args) {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.setMt2(t2);

        t1.start();
        t2.start();
    }
}
