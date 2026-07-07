package Assignment3_DP;

public class DecoratorDP {

    public static void main(String[] args) {

        Pizza p1 = new MushroomDecorator(new Basepizza());
        System.out.println(p1.getDesc() + ": $" + p1.cost() + ", " + p1.calories() + "cal");

        Pizza p2 = new CheeseDecorator(new MushroomDecorator(new Basepizza()));
        System.out.println(p2.getDesc() + ": $" + p2.cost() + ", " + p2.calories() + "cal");
    }
}

interface Pizza{
    double cost();
    int calories();
    String getDesc();
}

class Basepizza implements Pizza{

    @Override
    public double cost() {
        return 100.0;
    }

    @Override
    public int calories() {
        return 100;
    }

    @Override
    public String getDesc() {
        return "BasePizza";
    }
}

abstract class Decorator implements Pizza{
    Pizza pizza;

    Decorator(Pizza p){
        this.pizza=p;
    }

    // Delegate un-overridden methods
    public String getDesc() { return pizza.getDesc(); }
    public double cost() { return pizza.cost(); }
    public int calories() { return pizza.calories(); }

//    Purpose of Delegate Methods (Why Add Them?)
//1. Future-Proofing (Most Important)
//    If you add a new decorator that doesn't override all methods:
}

class CheeseDecorator extends Decorator{

    CheeseDecorator(Pizza p){
        super(p);
    }

    @Override
    public double cost() {
        return pizza.cost()+50.5;
    }

    @Override
    public int calories() {
        return pizza.calories()+50;
    }

    @Override
    public String getDesc() {
        return pizza.getDesc()+" Cheese";
    }
}
class MushroomDecorator extends Decorator{

    MushroomDecorator(Pizza p){
        super(p);
    }

    @Override
    public double cost() {
        return pizza.cost()+60.6;
    }

    @Override
    public int calories() {
        return pizza.calories()+60;
    }

    @Override
    public String getDesc() {
        return pizza.getDesc()+" Mushroom";
    }
}

