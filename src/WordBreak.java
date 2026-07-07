
public class WordBreak {

    public static void main(String[] args) {

//        t1 : 1
//        t2 : 1
//        t1 : 2
//        t2 : 2
//        t1 : 3
//        t2 : 3

        NumberPrinter resource = new NumberPrinter(5);

        Thread t1 = new Thread(resource::printThread1);

        Thread t2 = new Thread(resource::printThread2);

        t1.start();
        t2.start();
    }


}

class NumberPrinter{

    int num;
    int cur;
    boolean t1Turn;
    public NumberPrinter(int n){
        this.num = n;
        this.cur=1;
        this.t1Turn=true;
    }


    synchronized void printThread1(){
        while(cur<=num){
            if(!t1Turn){
                try{
                    wait();
                }catch(InterruptedException e){
                    System.out.println("waiting by t1");
                }
            }
            System.out.println("Print Thread 1 - "+ cur);
            t1Turn = !t1Turn;
            notifyAll();
        }
    }

    synchronized void printThread2(){
        while(cur<=num){
            if(t1Turn){
                try{
                    wait();
                }catch(InterruptedException e){
                    System.out.println("waiting bt t2");
                }
            }
            System.out.println("Print Thread 2 - "+ cur);
            cur++;
            t1Turn = !t1Turn;
            notifyAll();
        }
    }
}

















