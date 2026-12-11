package MultiThreading;


class firstThread extends Thread {
    @Override
    public void run(){
        for(int i =1;i<=10;i++){
            System.out.println("i : "+i);
            try {
                Thread.yield();
            }catch (Exception ex){
                System.out.println(ex);
            }
        }
    }
}

 class secondthread implements Runnable{
    @Override
     public void run(){
        for(int j= 11;j<= 20;j++){
            System.out.println("j :" +j);
        }
        try {
            Thread.yield();
        }catch (Exception ex){
            System.out.println(ex);
        }
    }
}

public class demo {
    public static void main(String[] args) {
        firstThread firstThread = new firstThread();
        firstThread.start();

        secondthread secondthread = new secondthread();
        Thread thread = new Thread(secondthread);
        thread.start();

    }
}
