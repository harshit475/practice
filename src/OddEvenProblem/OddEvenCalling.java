package OddEvenProblem;

public class OddEvenCalling {


    public static void main(String[] args) {

        ShareResource obj = new ShareResource(12);

        Thread even = new Thread(obj::evenIncrement);
        Thread odd = new Thread(obj::oddIncrement);

        odd.start();
        even.start();


        ShareResourceString obj2 = new ShareResourceString(12);

        Thread aTh = new Thread(() -> {
            try {
                obj2.printA();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread bTh = new Thread(() -> {
            try {
                obj2.printB();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        aTh.start();
        bTh.start();



    }
}
