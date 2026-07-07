package Assignment2_Transaction;

public class TransactionLogger {

    private static volatile TransactionLogger loggerInstance;

    private TransactionLogger(){}

    public static TransactionLogger getTransactionLoggerInstace(){
        if(loggerInstance==null){
            synchronized (TransactionLogger.class){
                if(loggerInstance==null){
                    loggerInstance =  new TransactionLogger();
                }
            }
        }
        return loggerInstance;
    }

    public void log(String log){
        System.out.println("-------Inside Print logs method ------");
        System.out.println(log);
    }

}
