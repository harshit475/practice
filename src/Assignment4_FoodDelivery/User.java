package Assignment4_FoodDelivery;

import java.util.ArrayList;
import java.util.List;


interface IOrderStateObserver{
    void update(IOrderState orderState);
}
public class User implements IOrderStateObserver{

    String name;
    List<Order>  orderList;

    User(String name){
        System.out.println("User created with name - "+ name);
        this.name = name;
        this.orderList = new ArrayList<>();
    }

    public void update(IOrderState orderState){
        System.out.println("Sending notification to User "+name+", Current OrderState -" + orderState.getClass().getName());
    }
}

class Restaurant implements IOrderStateObserver{

    String name;

    Restaurant(String name){
        this.name = name;
    }

    public void update(IOrderState orderState){
        System.out.println("Sending notification to Restaurant : "+name+", Current OrderState -" + orderState.getClass().getName());
    }
}

class DeliveryPartner implements IOrderStateObserver {
     String name;

    public DeliveryPartner(String name) {
        this.name = name;
    }

    @Override
    public void update(IOrderState state) {
        System.out.println("Notification to Delivery Partner [" + name + "]: Order is now " + state.getClass().getSimpleName());
    }
}

class Order{

    Cart cart;
    OrderStateContext orderStateContext;
    User user;
    Restaurant restaurant;
    IPayment payment;

    Order(Cart cart, User user, IPayment paymentMethod, Restaurant restaurant){
        this.cart = cart;
        this.restaurant = restaurant;
        this.orderStateContext = new OrderStateContext();
        this.user = user;
        this.payment = paymentMethod;

        // Attach Observers
        this.orderStateContext.addObserver(user);
        this.orderStateContext.addObserver(restaurant);
    }

    void completePayment(){
        payment.doPay(cart.getCartValue());
    }
    void placeOrder(){
        System.out.println("Order placed");

        orderStateContext = new OrderStateContext();
    }


}

interface IPayment{

    void doPay(int amt);
}

class CardPayment implements IPayment{

    @Override
    public void doPay(int amt) {
        System.out.println("Payment done for amt - "+amt + " via Card ");
    }
}
