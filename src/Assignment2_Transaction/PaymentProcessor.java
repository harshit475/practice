

package Assignment2_Transaction;

//public class FactoryDP {
//
//    public static void main(String[] args) {
//
//        PaymentProcessor paymentMethod = PaymentProcessorFactory .getProcessor(PaymentType.UPI);
//        if(paymentMethod==null){
//            System.out.println("Invalid PaymentProcessor type passed");
//        }
//        else paymentMethod.pay(500);
//    }
//}

enum PaymentType{
    UPI,
    CREDITCARD,
    NETBANKING
}
class PaymentProcessorFactory {
    public static PaymentProcessor getProcessor(PaymentType type){
        switch (type){
            case UPI -> {return new Upi();}
            case CREDITCARD -> {return new CreditCard();}
            case NETBANKING -> {return new Netbanking();}
        }
        return null;
    }
}
public interface PaymentProcessor{
    void pay(int amt);
}

class Upi implements PaymentProcessor{

    @Override
    public void pay(int amt) {
        System.out.println("Paid via UPI - Rs "+amt);
    }
}
class CreditCard implements PaymentProcessor {

    @Override
    public void pay(int amt) {
        System.out.println("Paid via CC - Rs "+amt);
    }
}
class Netbanking implements PaymentProcessor{

    @Override
    public void pay(int amt) {
        System.out.println("Paid via Netbanking - Rs "+amt);
    }
}
