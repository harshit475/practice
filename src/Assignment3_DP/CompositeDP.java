package Assignment3_DP;

public class CompositeDP {

    public static void main(String[] args) {
        Expression one = new Number(1);
        Expression two = new Number(2);
        Expression three = new Number(3);
        Expression mult = new ExpressionEval(two,three,'*');
        Expression plus = new ExpressionEval(one,mult,'+');
        System.out.println(plus.evaluate());
    }
}

interface Expression{
    double evaluate();
}

class Number implements Expression{

    double number;

    Number(double number){
        this.number=number;
    }
    @Override
    public double evaluate() {
        return this.number;
    }
}

class ExpressionEval implements Expression{
    Expression leftExpression;
    Expression rightExpression;
    char operation;

    public ExpressionEval(Expression leftExpression, Expression rightExpression, char operation) {
        this.leftExpression = leftExpression;
        this.rightExpression = rightExpression;
        this.operation = operation;
    }

    @Override
    public double evaluate() {
        double leftVal = leftExpression.evaluate();
        double rightVal = rightExpression.evaluate();

        return switch (this.operation) {
            case '+' -> leftVal + rightVal;
            case '*' -> leftVal * rightVal;
            case '-' -> leftVal - rightVal;
            case '/' -> leftVal / rightVal;
            default -> -1;
        };
    }
}


