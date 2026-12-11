package MultiThreading;

public class Consumer extends Thread{
Buffer buffer;
public  Consumer(Buffer buffer){
    this.buffer =  buffer;
}
@Override
    public void run(){
    buffer.consume();
    try {
        Thread.sleep(500);
    }catch (InterruptedException ex){}
}
}
