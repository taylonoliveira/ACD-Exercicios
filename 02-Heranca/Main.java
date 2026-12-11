public class Main {
    public static void main(String[] args) {
        Vehicle v = new Vehicle(5, 10, 20);
        Truck t = new Truck(2, 30, 10, 1000);
        OffRoad o = new OffRoad(4, 15, 12, 25);
        // Mesmo tipo de referência, mas cada objeto tem seu próprio toString.
        Vehicle[] veiculos = {v, t, o};
        for (Vehicle x : veiculos) System.out.println(x);
        if (v.range() != 200 || t.range() != 300 || o.range() != 180) throw new AssertionError();
        t.setCargoCap(1200); o.setGroundClearance(30); v.setPassengers(6);
        if (t.getCargoCap() != 1200 || o.getGroundClearance() != 30 || v.getPassengers() != 6) throw new AssertionError();
        System.out.println("Testes OK");
    }
}
