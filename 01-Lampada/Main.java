public class Main {
    public static void main(String[] args) {
        Bateria b = new Bateria(100);
        Lampada l = new Lampada(b);
        Interruptor i = new Interruptor();
        i.adicionarLampada(l);
        i.ligar();
        System.out.println("Acesa: " + l.isAcesa() + " | Carga: " + b.getCarga());
        if (!l.isAcesa() || b.getCarga() != 99) throw new AssertionError();
        i.ligar();
        if (b.getCarga() != 99) throw new AssertionError();
        i.desligar();
        System.out.println("Acesa: " + l.isAcesa());
        if (l.isAcesa()) throw new AssertionError();
        Lampada semEnergia = new Lampada(new Bateria(0));
        i.adicionarLampada(semEnergia);
        i.ligar();
        if (semEnergia.isAcesa() || b.getCarga() != 98) throw new AssertionError();
        System.out.println("Testes OK");
    }
}
