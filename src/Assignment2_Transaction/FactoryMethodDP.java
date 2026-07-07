package Assignment2_Transaction;
//
//public class FactoryMethodDP {
//    public static void main(String[] args) {
//
////        PaymentProcessor paymentMethod = PaymentProcessorFactory .getProcessor(PaymentType.UPI);
////        if(paymentMethod==null){
////            System.out.println("Invalid PaymentProcessor type passed");
////        }
////        else paymentMethod.pay(500);
//
//        PaymentProcessorFactory factory = new CreditCardFactory();
//        PaymentProcessor paymentMethod = factory.getPaymentMethod();
//        paymentMethod.pay(500);
//    }
//}

//enum PaymentType{
//    UPI,
//    CREDITCARD,
//    NETBANKING
//}

//class PaymentProcessorFactory {
//    public static PaymentProcessor getProcessor(PaymentType type){
//        switch (type){
//            case UPI -> {return new Upi();}
//            case CREDITCARD -> {return new CreditCard();}
//            case NETBANKING -> {return new Netbanking();}
//        }
//        return null;
//    }
//}

//interface PaymentProcessorFactory{
//    PaymentProcessor getPaymentMethod();
//}
//
//class UpiFactory implements PaymentProcessorFactory{
//
//    @Override
//    public PaymentProcessor getPaymentMethod() {
//        return new Upi();
//    }
//}
//
//class CreditCardFactory implements PaymentProcessorFactory{
//
//    @Override
//    public PaymentProcessor getPaymentMethod() {
//        return new CreditCard();
//    }
//}
//
//class NetBankingFactory implements PaymentProcessorFactory{
//
//    @Override
//    public PaymentProcessor getPaymentMethod() {
//        return new Netbanking();
//    }
//}
//
//public interface PaymentProcessor{
//    void pay(int amt);
//}
//
//class Upi implements PaymentProcessor{
//
//    @Override
//    public void pay(int amt) {
//        System.out.println("Paid via UPI - Rs "+amt);
//    }
//}
//class CreditCard implements PaymentProcessor{
//
//    @Override
//    public void pay(int amt) {
//        System.out.println("Paid via CC - Rs "+amt);
//    }
//}
//class Netbanking implements PaymentProcessor{
//
//    @Override
//    public void pay(int amt) {
//        System.out.println("Paid via Netbanking - Rs "+amt);
//    }
//}
