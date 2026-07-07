package Assignment5_MockInterview;

import Assignment2_Transaction.TransactionLogger;

import java.security.spec.RSAOtherPrimeInfo;
import java.util.PriorityQueue;

public class Job_Scheduler {

    /*
    Task -

    One time task, scheduled task
    task assigner
    ticker
    Workers(Threads) to execute tasks

    Flow :
    - 2 Type of Scheduled Task - One Time task , Repeated Task(hourly, daily, monthly)
    - Insert task into PQ in execution time order
    - Execute task on time
    - If task fails/ delay - skip / insert into seperate DLQ

    FR :
    -  User can create task of any type. Created task is inserted into the queue as per execution time.
    -  For repeated task - execute it and insert it again into queue for next execution
    -


    NFR :
    - Large number of task created at once
    - Multihtreads are not assigned same task
    -

    Entity :

    Task : - Abstract class
    - taskName
    - executionTime
    - creratedBy
    - createdAt

    + executeTask()


     */

    public static void main(String[] args) {

        //Create task manager having taskQueue
        TaskManager taskManager = TaskManager.getTaskManager();

        Task t1 = new OneTimeTask("a", 2, taskManager);
        Task t2 = new OneTimeTask("b", 3, taskManager);
        Task t3 = new RepeatingTask("c", 2, taskManager);



    }
}

abstract class  Task {

    String taskName;
    int executionTime;
    TaskManager taskManager;

    Task(String taskName, int executionTime, TaskManager taskManager){
        taskName = taskName;
        executionTime = executionTime;
        taskManager = taskManager;
    }

    abstract void executeTask();
}

class OneTimeTask extends Task{

    OneTimeTask(String taskName, int executionTime, TaskManager taskManager){
        super(taskName, executionTime, taskManager);
    }
    @Override
    public void executeTask() {
        taskManager.pullTask();
        System.out.println(taskName + " - executing one time task at - "+ this.executionTime);
    }
}

class RepeatingTask extends Task{
    RepeatingTask(String taskName, int executionTime, TaskManager taskManager){
        super(taskName, executionTime, taskManager);
    }
    @Override
    public void executeTask() {
        System.out.println(taskName + " - executing repeating task at - "+ this.executionTime);

        // Insert task again into the execution queue
        Task t = new RepeatingTask(this.taskName, this.executionTime+24, this.taskManager);
        taskManager.insertTask(t);
    }
}

class TaskManager{          //Singelton class
    private static TaskManager taskManager;
    private PriorityQueue<Task> q;

    private TaskManager(){}

    public static TaskManager getTaskManager(){
        if(taskManager==null){
            synchronized (TransactionLogger.class){
                if(taskManager==null){
                    taskManager = new TaskManager();
                    taskManager.q = new PriorityQueue<>((a,b)-> a.executionTime-b.executionTime);
                }
            }
        }
        return taskManager;
    }

    synchronized void insertTask(Task task){
        q.add(task);
    }

    synchronized Task pullTask(){
        return q.poll();
    }

    void executeTask(Task t){
        t.executeTask();
    }

}






