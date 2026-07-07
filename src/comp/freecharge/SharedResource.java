package comp.freecharge;

public class SharedResource {

    int cnt = 0;

    SharedResource(){

    }
    synchronized void printOdd() throws InterruptedException {
        while(cnt%2==0){    // if even
            wait();
        }

        System.out.println(cnt);
        cnt++;
        notifyAll();
    }

    synchronized void printEven() throws InterruptedException {
        while(cnt%2==1){    //if odd
            wait();
        }
        System.out.println(cnt);
        cnt++;
        notifyAll();
    }

}
