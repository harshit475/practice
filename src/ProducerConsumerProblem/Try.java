package ProducerConsumerProblem;

public class Try {

    public static void main(String[] args) {

        SharedResource obj = new SharedResource(3);

        Thread pt = new Thread(() -> {
            try{
                obj.addItem(1);
                obj.addItem(2);
                obj.addItem(3);
                obj.addItem(4);
                obj.addItem(5);
                obj.addItem(6);
            }catch (Exception e){
                //
            }
        });

        Thread ct = new Thread(()->{
            try {
                obj.removeItem();
                obj.removeItem();
                obj.removeItem();
                obj.removeItem();
                obj.removeItem();
                obj.removeItem();
            }
            catch (Exception e){
                //
            }
        });

        pt.start();
        ct.start();
    }
}
