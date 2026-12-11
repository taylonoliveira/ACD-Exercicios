import java.util.ArrayList;
public class Multiplication extends Expression {
    private ArrayList<Expression> expressions = new ArrayList<>();
    public Multiplication(Expression... valores) {
        if (valores.length < 2) throw new IllegalArgumentException("Use pelo menos dois operandos");
        for (Expression e : valores) expressions.add(e);
    }
    public double evaluate() {
        double resultado = 1;
        // Cada operando pode ser um número ou outra operação inteira.
        for (Expression e : expressions) resultado *= e.evaluate();
        return resultado;
    }
}
