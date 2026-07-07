package ObserverDP;

import java.util.ArrayList;
import java.util.List;

public class ItemObservableImpl implements ItemObservable{

    int cnt;
    List<ItemObserver> itemObserverList;

    ItemObservableImpl(){
        this.cnt = 0;
        this.itemObserverList = new ArrayList<>();
    }

    @Override
    public void add(ItemObserver obs) {
        itemObserverList.add(obs);
    }

    @Override
    public void remove(ItemObserver obs) {
        itemObserverList.remove(obs);
    }

    @Override
    public void notifyAl(){
        for(ItemObserver obs : itemObserverList){
            obs.update();
        }
    }

    @Override
    public void setData(int k) {
        if(cnt==0){
            notifyAl();
        }
        cnt = k;
    }

    @Override
    public int getData() {
        return cnt;
    }
}
