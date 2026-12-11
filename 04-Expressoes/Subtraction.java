import java.util.ArrayList;
public class Subtraction extends Expression {
    private ArrayList<Expression> expressions = new ArrayList<>();
    public Subtraction(Expression a, Expression b) {
        expressions.add(a); expressions.add(b);
    }
    public double evaluate() {
        double a = expressions.get(0).evaluate();
        double b = expressions.get(1).evaluate();
        return a - b;
    }
}
