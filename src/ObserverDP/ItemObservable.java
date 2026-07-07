package ObserverDP;

public interface ItemObservable {

    void add(ItemObserver ph);

    void remove(ItemObserver ph);

    void notifyAl();

    void setData(int k);

    int getData();
}
