package MultiThreading;

import java.util.ArrayList;
import java.util.List;

public class Buffer {
    private List<Integer> integerList;
    private int capacity;

    public Buffer() {
        integerList = new ArrayList<>();
        capacity = 10;
    }

    public synchronized void produce(int i) {
        if (integerList.size() == capacity) {
            try {
                this.wait();
            } catch (InterruptedException ex) {
                System.out.println(ex);
            }
        }
        integerList.add(i);
        System.out.println("Element is produced : " + i);
        this.notify();
    }

    public synchronized void consume() {
        if (integerList.size()==5){
            try {
                wait();
            }catch (InterruptedException ex){
                System.out.println(ex);
            }
        }
        integerList.removeLast();
        System.out.println("Element is cosumed : "+integerList);
       notify();
    }
}
