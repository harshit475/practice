package Assignment5_MockInterview;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Splitwise {
/*

     Flow -
    -> Group creation
    -> A lend money to B
    -> A can define split (percentage, direct amount, etc)
    -> balance sheet maintain
    -> Total Expense, Your share
    -> Who you owe, who pays you

    FR :
    1. User can create group
    2. User can add expense and choose split strategy
    3. Maintain balance sheet for every user
    4. Main group dashboard shows -
        1. history of expenses ,
        2. Who owe you
        3. who pays you
        4. Group total expense
        5. your share

    NFR :
    1. Consistency >> Availability
    2. Concurrency is maintained

    Good to have - Double money addition taken care - idempotency key pass

    Entities :
    1. User -
        - userName
        - mobileNumber
        - balanceSheet

    2. Group
        - List<User>
        + addUser()
        + removeUser()

    3. BalanceSheet


    4. Expense -
        - amount
        - createUser
        - expenseSplitList
        + addExpense(totalAmt, splitStrategy, expenseSplitList) - performs validation of amount entered

    6. ExpenseSplit -
        - user
        - splitPart

    5. ExpenseType - Enum
        - PERCENTAGE
        - DIRECT_AMOUNT

    6. ISplitStrategy - Interface
        + boolean validateSplit(int totalAmt, List<ExpenseSplit> expenseSplitList)
        + addAmountToComsumeUser()

*/


}

class User{

    String userName;
}

//class Group{
//    List<User> userList = new ArrayList<>();
//
//    void addUser(User user){
//        userList.add(user);
//    }
//
//    // remove user
//}

class BalanceSheet{
    Map<User, Map<User, Integer>> map = new HashMap<>();

    void addExpenseToBalanceSheet(User fromUser, User toUser, int amt){
        // it does 1 entry -
        // Example  - 100 rs expense , 10rs harsh, 30rs Omkar, 60rs Gurnish - 3 entries

        if(map.containsKey(fromUser)){
            //represents user A owes or pays other users what amount
            Map<User,Integer> userExpenseMembersMap = map.get(fromUser);
            int curOweOrPayAmt = userExpenseMembersMap.get(toUser);
            curOweOrPayAmt += amt;
        }
    }

    Map<User,Integer> userExpenseHistory(User user){
        return map.get(user);
    }

    int userCurOweOrPayAmt(User user){
        Map<User,Integer> userExpenseMembersMap= map.get(user);
        List<Integer> expenseList = (List<Integer>) userExpenseMembersMap.values();

        int totalCurOweOrPayAmt = 0;
        for(int expense : expenseList){
            totalCurOweOrPayAmt += expense;
        }
        return totalCurOweOrPayAmt;
    }
}
class Expense{
    int totalAmt;
    User createUser;
    List<ExpenseSplit> expenseSplitList;
    BalanceSheet balanceSheet;

    void addExpense(int totalAmt, ISplitStrategy splitStrategy,
                    List<ExpenseSplit> expenseSplitList){
        if(!splitStrategy.validateSplit(totalAmt, expenseSplitList)){
            System.out.println("Invalid Split Parts Added");
        }


        for(ExpenseSplit split : expenseSplitList){
            balanceSheet.addExpenseToBalanceSheet(createUser, split.consumingUser, split.splitPart);
            balanceSheet.addExpenseToBalanceSheet(split.consumingUser, createUser, (-1)*split.splitPart);
        }
    }
}

class ExpenseSplit{
    User consumingUser;
    int splitPart;
}

interface ISplitStrategy{
    boolean validateSplit(int totalAmt, List<ExpenseSplit> expenseSplitList);
}

class PercentageSplitStrategy implements ISplitStrategy{
    @Override
    public boolean validateSplit(int totalAmt, List<ExpenseSplit> expenseSplitList) {
        int totalPercentage = 0;
        for(ExpenseSplit split : expenseSplitList){
            totalPercentage+= split.splitPart;
        }
        return totalPercentage==100;
    }
}






















