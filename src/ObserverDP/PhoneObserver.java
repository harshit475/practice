package ObserverDP;

public class PhoneObserver implements ItemObserver{

    ItemObservable itemObservable;

    PhoneObserver(ItemObservable itemObservable){
        this.itemObservable = itemObservable;
    }

    @Override
    public void update() {

        System.out.println("Phone notification : Item is in stock");

    }

}
