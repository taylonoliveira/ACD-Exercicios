public class Teste {
    public static void main(String[] args) {
        double[] esperados = {80,70,35,32,30,7,6,10};
        for (int id = 1; id <= 8; id++) {
            Equipment e = id <= 5 ? new EquipmentWithLesson(id) : new EquipmentWithoutLesson(id);
            if (new Rental(60, e).totalPrice() != esperados[id-1]) throw new AssertionError();
        }
        EquipmentWithLesson jet = new EquipmentWithLesson(1);
        jet.setHasLesson(true);
        Rental r = new Rental(90, jet);
        if (r.totalPrice() != 115) throw new AssertionError();
        Rental outro = new Rental(60, new EquipmentWithoutLesson(8));
        if (outro.getContract() != r.getContract()+1) throw new AssertionError();
        try { new EquipmentWithLesson(8); throw new AssertionError(); } catch (InvalidEquipmentException e) { }
        try { new EquipmentWithoutLesson(1); throw new AssertionError(); } catch (InvalidEquipmentException e) { }
        try { new Rental(0, jet); throw new AssertionError(); } catch (IllegalArgumentException e) { }
        Rentables lista = new Rentals(); lista.newRental(1, 90, true);
        if (lista.size() != 1 || lista.listAll().isEmpty()) throw new AssertionError();
        System.out.println(r); System.out.println("Testes OK");
    }
}
