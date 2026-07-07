package Assignment2_Transaction;

import java.time.LocalDateTime;

//Usage -  where class has multiple fields and we need to create object using combinations of some fields. So, we use this DP to avoid creating multiple constructors

//- In Outer class :
//1. All fields will be private final
//2. All field Contructor will be private
//3. If you want to get field values after object creation add public getter methods

//In Builder class :
//1. public static class - to access its method without creating its object
//2. All fields will be there
//3. Mandatory fields will be private final
//4. Non mandatory fields will be only private
//5. public contructor with mandatory fields only
//6. Setter methods will only be created for non mandatory fields


// Will be called though psvm from other class via -
// Transaction txn = new Transaction.TransactionBuilder("txn1", "cust1", 1000.0)
//                .setCurrency("INR")
//                .setNotes("Test payment")
//                .build();

public class Transaction {
    private final String transactionId;
    private final String customerId;
    private final int amount;
    private final String currency;
    private final String notes;
    private final LocalDateTime timestamp;

    private Transaction(String transactionId, String customerId, int amount, String currency, String notes, LocalDateTime  timestamp) {
        this.transactionId = transactionId;
        this.customerId = customerId;
        this.amount = amount;
        this.currency = currency;
        this.notes = notes;
        this.timestamp = timestamp;
    }
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getNotes() {
        return notes;
    }

    public String getCurrency() {
        return currency;
    }

    public int getAmount() {
        return amount;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public static class TransactionBuilder {
        private final String transactionId;
        private final String customerId;
        private final int amount;
        private  String currency;
        private  String notes;
        private  LocalDateTime timestamp;

        public TransactionBuilder(String transactionId, String customerId, int amount) {
            if (transactionId == null || transactionId.isEmpty()) {
                throw new IllegalArgumentException("transactionId is mandatory");
            }
            if (customerId == null || customerId.isEmpty()) {
                throw new IllegalArgumentException("customerId is mandatory");
            }
            if (amount <= 0) {
                throw new IllegalArgumentException("amount must be positive");
            }
            this.transactionId = transactionId;
            this.customerId = customerId;
            this.amount = amount;
        }

        public TransactionBuilder setCurrency(String currency){
            this.currency = currency;
            return this;
        }
        public TransactionBuilder setNotes(String notes){
            this.notes = notes;
            return this;
        }
        public TransactionBuilder setTimestamp(LocalDateTime timestamp){
            this.timestamp = timestamp;
            return this;
        }

        public Transaction build() {
            return new Transaction(this.transactionId,this.customerId,this.amount,this.currency,this.notes,this.timestamp);
        }
    }

}
