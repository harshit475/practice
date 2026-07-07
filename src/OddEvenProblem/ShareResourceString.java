package OddEvenProblem;

public class ShareResourceString {

    int limit;
    int cur;

    public ShareResourceString(int n){
        this.limit=n;
        this.cur = 0;
    }

    public synchronized void printA() throws InterruptedException {
        while(cur<=limit){
            while(cur%2==1){
                wait();
            }
            System.out.print("A");
            cur++;
            notifyAll();
        }
    }

    public synchronized void printB() throws InterruptedException {
        while(cur<=limit){
                while(cur%2==0){
                    wait();
                }
                System.out.print("B");
                cur++;
                notifyAll();
        }

    }

}
