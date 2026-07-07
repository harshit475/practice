package Assignment4_FoodDelivery;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class FoodDeliveryApp {

    public static void main(String[] args) {

        IFoodItem cheesePizza = new Cheese(new Pizza());
        IFoodItem chickenBurger = new Chicken(new Burger());
        Cart foodCart = new Cart();
        foodCart.addItem(cheesePizza);
        foodCart.addItem(chickenBurger);
        System.out.println("Total Cart Value before coupon - "+foodCart.getCartValue());

        foodCart.coupon = new DiwaliCoupon();
        System.out.println("Total Cart Value after coupon - "+ foodCart.getCartValue());

        DeliveryPartner deliveryPartner = new DeliveryPartner("Ajay");
        Restaurant restaurant = new Restaurant("Dominoz");

        User user = new User("Harshit");
        Order order = new Order(foodCart,user,new CardPayment(), restaurant);
        order.completePayment();
//        order.placeOrder();

        order.orderStateContext.confirm();
        order.orderStateContext.prepare(deliveryPartner);
        order.orderStateContext.outForDelivery();
        order.orderStateContext.deliver();
        order.orderStateContext.cancel();

        // 1. Setup Food Items (Decorator Pattern)
//        IFoodItem pizza = new Cheese(new Pizza()); // Pizza with Cheese
//        IFoodItem burger = new Chicken(new Burger()); // Burger with Chicken
//
//        // 2. Setup Cart
//        Cart cart = new Cart();
//        cart.addItem(pizza);
//        cart.addItem(burger);
//
//        // 3. Setup Actors (Observers)
//        User user = new User("Harshit");
//        Restaurant restaurant = new Restaurant("Pizza Hut");
//
//        // 4. Create Order with Payment Strategy
//        // This attaches User and Restaurant as initial observers
//        Order order = new Order(cart, user, new CardPayment(), restaurant);
//
//        System.out.println("--- Starting Order Process ---");
//
//        // 5. Complete Payment
//        order.completePayment();
//
//        // 6. Place/Confirm Order
//        // Transitions state to ConfirmOrderState -> Notifies User & Restaurant
//        order.orderStateContext.confirm();
//
//        System.out.println("\n--- Assigning Delivery Partner at Preparation ---");
//
//        // 7. Prepare Order & Add Delivery Partner (Dynamic Observer)
//        DeliveryPartner deliveryPartner = new DeliveryPartner("John Doe");
//        order.orderStateContext.prepare(deliveryPartner);
//
//        System.out.println("\n--- Moving to Delivery ---");
//
//        // 8. Out for Delivery -> Notifies User, Restaurant, AND Delivery Partner
//        order.orderStateContext.outForDelivery();
//
//        // 9. Delivered -> Notifies all 3 observers
//        order.orderStateContext.deliver();
//
//        System.out.println("\n--- Final State Check ---");
//        // Attempting to cancel after delivery (Should be blocked by State Logic)
//        order.orderStateContext.cancel();


    }
}


interface ICoupon {

    int getPriceAfterCoupon(int cartValue);
}

class DiwaliCoupon implements ICoupon{

    @Override
    public int getPriceAfterCoupon(int cartValue) {
       System.out.println("Diwali coupon applied");
       return (int) (cartValue-(0.1)*cartValue);
    }
}

class RegularCoupon implements ICoupon{

    @Override
    public int getPriceAfterCoupon(int cartValue) {
        System.out.println("Regular coupon applied");
        return (int) (cartValue-(0.05)*cartValue);
    }
}

class Cart{
    Map<IFoodItem, Integer> cartItems ;
    ICoupon coupon;

    Cart(){
        cartItems = new HashMap<>();
    }

    void addItem(IFoodItem foodItem){
        cartItems.put(foodItem, cartItems.getOrDefault(foodItem, 0) + 1);
        System.out.println("Successfully added to the cart - " + foodItem.getName());
    }

    int getCartValue(){
        int totalValue=0;
        for(IFoodItem foodItem : cartItems.keySet()){
            totalValue+= foodItem.getCost()*cartItems.get(foodItem);
        }

        if(coupon!=null){
            return coupon.getPriceAfterCoupon(totalValue);
        }
        return totalValue;
    }
}
interface IFoodItem{
    int getCost();
    String getName();
}

class Pizza implements IFoodItem{
    @Override
    public int getCost(){
        return 100;
    }
    @Override
    public String getName(){
        return "Pizza";
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof Pizza)) return false;

        Pizza pizza = (Pizza) o;

        return Objects.equals(this.getName(), pizza.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName());
    }
}

class Burger implements IFoodItem{
    @Override
    public int getCost(){
        return 50;
    }
    @Override
    public String getName(){
        return "Burger";
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof Burger)) return false;

        Burger burger = (Burger) o;

        return Objects.equals(this.getName(), burger.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName());
    }
}

abstract class AddOns implements IFoodItem{
    public IFoodItem foodItem;

    AddOns(IFoodItem foodItem){
        this.foodItem = foodItem;
    }

    @Override
    public int getCost(){
        return this.foodItem.getCost();
    }
    @Override
    public String getName(){
        return this.foodItem.getName();
    }
}

class Cheese extends AddOns{
    Cheese(IFoodItem foodItem){
        super(foodItem);
        System.out.println("Cheese Added to - " + this.foodItem.getName());
    }

    @Override
    public int getCost() {
        return this.foodItem.getCost()+10;
    }

    @Override
    public String getName(){
        return "Cheese"+this.foodItem.getName();
    }
}

class Chicken extends AddOns{
    Chicken(IFoodItem foodItem){
        super(foodItem);
        System.out.println("Chicken Added to - " + this.foodItem.getName());
    }

    @Override
    public int getCost() {
        return this.foodItem.getCost()+20;
    }

    @Override
    public String getName(){
        return "Chicken"+this.foodItem.getName();
    }
}


