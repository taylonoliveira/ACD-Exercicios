import java.util.ArrayList;
public class Division extends Expression {
    private ArrayList<Expression> expressions = new ArrayList<>();
    public Division(Expression a, Expression b) {
        expressions.add(a); expressions.add(b);
    }
    public double evaluate() {
        double a = expressions.get(0).evaluate();
        double b = expressions.get(1).evaluate();
        if (b == 0) throw new ArithmeticException("Divisão por zero");
        return a / b;
    }
}
