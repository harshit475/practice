package practice;

public class DBConnection {

    private static volatile DBConnection instance;

    private DBConnection(){}

    public static DBConnection getInstance(){

        if(instance==null){
            synchronized (DBConnection.class){
                if(instance==null){
                    instance = new DBConnection();
                }
            }
        }

        return instance;
    }

    public void runQuery(String query){
        System.out.println("Run SQL Query"+ query);
    }
}
