package ObserverDP;

public class Main {

    public static void main(String[] args) {

        ItemObservable observable = new ItemObservableImpl();

        ItemObserver obs1 = new LaptopObserver(observable);
        ItemObserver obs2 = new PhoneObserver(observable);

        observable.add(obs1);
        observable.add(obs2);

        observable.setData(3);
        observable.setData(0);
        observable.setData(3);

    }
}
