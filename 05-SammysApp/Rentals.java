import java.util.ArrayList;
public class Rentals implements Rentables {
    private ArrayList<Rental> rentals = new ArrayList<>();
    public String newRental(int id, int time, boolean hasLesson) {
        Equipment e;
        if (id >= 1 && id <= 5) {
            EquipmentWithLesson eq = new EquipmentWithLesson(id);
            eq.setHasLesson(hasLesson);
            e = eq;
        } else {
            e = new EquipmentWithoutLesson(id);
            if (hasLesson) throw new IllegalArgumentException("Esse equipamento não possui aula");
        }
        Rental rental = new Rental(time, e);
        rentals.add(rental);
        return rental.toString();
    }
    public String listAll() {
        StringBuilder texto = new StringBuilder();
        for (Rental r : rentals) texto.append(r).append(System.lineSeparator());
        return texto.toString();
    }
    public int size() { return rentals.size(); }
}
