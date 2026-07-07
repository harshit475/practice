package Assignment2_Transaction;

public class TransactionProcessingSystem {
    public static void main(String[] args) {

        PaymentProcessor paymentMethod = PaymentProcessorFactory.getProcessor(PaymentType.UPI);


        Transaction txn = new Transaction.TransactionBuilder("123","Customer1",12)
                            .setCurrency("INR")
                            .build();

        paymentMethod.pay(txn.getAmount());

        TransactionLogger logger = TransactionLogger.getTransactionLoggerInstace();
        logger.log("Created Transaction successfully for Amount - " + txn.getAmount());

    }
}
