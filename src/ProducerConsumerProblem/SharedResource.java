package ProducerConsumerProblem;

import java.util.ArrayDeque;
import java.util.Deque;

public class SharedResource {

    Deque<Integer> q;
    int n;

    SharedResource (int n){
        this.n = n;
        this.q = new ArrayDeque<>(n);
    }

    public synchronized void addItem(int item) throws InterruptedException {

        System.out.println("inside add Item");

        while(q.size()==n){
            System.out.println("Queue is full, Waiting to get empty");
            wait();
        }

        q.addFirst(item);
        System.out.println("Item added successfully to queue : "+item);
        notifyAll();
    }

    public synchronized void removeItem() throws InterruptedException {

        System.out.println("inside remove Item");

        while(q.isEmpty()){
            System.out.println("Queue is Empty, Waiting to get fill");
            wait();
        }

        int a = q.removeLast();
        System.out.println("Item removed successfully to queue : "+a);
        notifyAll();
    }


}
