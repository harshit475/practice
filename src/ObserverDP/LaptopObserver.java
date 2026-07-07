package ObserverDP;

public class LaptopObserver implements ItemObserver{

    ItemObservable itemObservable;

    LaptopObserver(ItemObservable itemObservable){
        this.itemObservable = itemObservable;
    }

    @Override
    public void update() {

        System.out.println("Laptop notification : Item is in stock");

    }
}
