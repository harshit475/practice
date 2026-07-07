package Assignment4_FoodDelivery;

import java.util.ArrayList;
import java.util.List;

public class OrderStateContext {

    IOrderState currentState;
    List<IOrderStateObserver> observers = new ArrayList<>();

    OrderStateContext(){
        currentState = new CreateOrderState();
    }

    public void addObserver(IOrderStateObserver observer) {
        observers.add(observer);
    }

    void setOrderState(IOrderState orderState){
        if (currentState instanceof CancelledOrderState || currentState instanceof DeliveredOrderState) {
            System.out.println("Order is already in final state: " + currentState.getClass().getSimpleName());
            return;
        }
        this.currentState = orderState;
        notifyObservers();
    }

    void notifyObservers(){
        for(IOrderStateObserver observer : observers){
            observer.update(currentState);
        }
    }
    void confirm(){
        currentState.confirm(this);
    }
    void prepare(DeliveryPartner partner){
        currentState.prepare(this);

        // 2. Add the delivery partner as an observer at this specific moment
        this.addObserver(partner);

        System.out.println("System: Delivery Partner " + partner.name + " has been assigned to the order.");


    }
    public void outForDelivery() {
        currentState.outForDelivery(this);
    }

    public void deliver() {
        currentState.delivered(this);
    }

    public void cancel() {
        currentState.cancelled(this);
    }

}

interface IOrderState{


    void confirm(OrderStateContext context);
    void prepare(OrderStateContext context);
    void outForDelivery(OrderStateContext context);
    void delivered(OrderStateContext context);
    void cancelled(OrderStateContext context);

    default void invalidAction(String stateName) {
        System.out.println("Invalid action in " + stateName + " state");
    }
}

class CreateOrderState implements IOrderState{

    @Override
    public void confirm(OrderStateContext context) {
        System.out.println("Order Confirmed");
        context.setOrderState(new ConfirmOrderState());
    }

    @Override
    public void prepare(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void outForDelivery(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void delivered(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void cancelled(OrderStateContext context) {
        System.out.println("Order Cancelled");
        context.setOrderState(new CancelledOrderState());
    }
}

class ConfirmOrderState implements IOrderState{

    @Override
    public void confirm(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void prepare(OrderStateContext context) {
        System.out.println("Order Preparing");
        context.setOrderState(new PreparingOrderState());
    }

    @Override
    public void outForDelivery(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void delivered(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void cancelled(OrderStateContext context) {
        System.out.println("Order Cancelled");
        context.setOrderState(new CancelledOrderState());
    }
}

class PreparingOrderState implements IOrderState{

    @Override
    public void confirm(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void prepare(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void outForDelivery(OrderStateContext context) {
        System.out.println("Order Out for delivery");
        context.setOrderState(new OutForDeliveryOrderState());
    }

    @Override
    public void delivered(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void cancelled(OrderStateContext context) {
        System.out.println("Order Cancelled");
        context.setOrderState(new CancelledOrderState());
    }
}

class OutForDeliveryOrderState implements IOrderState{

    @Override
    public void confirm(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void prepare(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void outForDelivery(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void delivered(OrderStateContext context) {
        System.out.println("Order Delivered");
        context.setOrderState(new DeliveredOrderState());
    }

    @Override
    public void cancelled(OrderStateContext context) {
        System.out.println("Order Cancelled");
        context.setOrderState(new CancelledOrderState());
    }
}

class DeliveredOrderState implements IOrderState{

    @Override
    public void confirm(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void prepare(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void outForDelivery(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void delivered(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void cancelled(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }
}

class CancelledOrderState implements IOrderState{

    @Override
    public void confirm(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void prepare(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void outForDelivery(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void delivered(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }

    @Override
    public void cancelled(OrderStateContext context) {
        invalidAction(context.currentState.getClass().getName());
    }
}


