package OddEvenProblem;

public class ShareResource {

    private int cur;
    private int n;

    ShareResource(int n){
        this.cur = 0;
        this.n = n;
    }

    public synchronized void oddIncrement(){

        System.out.println("Inside Odd Synchronized");

        while(cur<n){
            try{
                if(cur%2==0){
                    wait();
                }
                else{
                    cur++;
                    System.out.println("Incremented cur from odd to even: " + cur);
                    notify();
                }
            }catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }

    public synchronized void evenIncrement(){
        System.out.println("Inside Even Synchronised");
        while(cur<n){
            try{
                if(cur%2==1){
                    wait();
                }
                else {
                    cur++;
                    System.out.println("Incremented cur from even to odd : " + cur);
                    notify();
                }
            }catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }

}
