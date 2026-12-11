public class Main {
    private static void conferir(Expression e, double esperado) {
        double resultado = e.evaluate();
        System.out.println(resultado);
        if (Math.abs(resultado - esperado) > 0.00001) throw new AssertionError();
    }
    public static void main(String[] args) {
        Expression soma = new Sum(new Number(10), new Number(20));
        conferir(new Multiplication(soma, new Subtraction(new Number(50), new Number(5))), 1350);
        conferir(new Sum(new Number(10), new Number(20), new Number(30)), 60);
        conferir(new Multiplication(soma, new Number(5)), 150);
        conferir(new Division(new Subtraction(new Number(100), new Number(20)), new Sum(new Number(5), new Number(3))), 10);
        conferir(new Subtraction(new Multiplication(soma, new Number(5)),
            new Sum(new Division(new Number(100), new Number(4)), new Number(7))), 118);
        try { new Division(new Number(1), new Number(0)).evaluate(); throw new AssertionError(); }
        catch (ArithmeticException e) { System.out.println(e.getMessage()); }
        System.out.println("Testes OK");
    }
}
