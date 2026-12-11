public class Rental {
    private static long nextContract = 1;
    private long contract;
    private int time;
    private double price;
    private Equipment equipment;
    public Rental(int time, Equipment equipment) {
        if (time <= 0) throw new IllegalArgumentException("Tempo deve ser positivo");
        this.time = time; this.equipment = equipment;
        price = equipment.getValue(time);
        // Cada aluguel novo pega o próximo número de contrato.
        contract = nextContract++;
    }
    public long getContract() { return contract; }
    public double totalPrice() { return price; }
    public String toString() {
        EquipmentAndValues taxas = equipment.getEquipmentAndValues();
        boolean aula = equipment instanceof EquipmentWithLesson && ((EquipmentWithLesson) equipment).hasLesson();
        return String.format("Contrato %d | %s | %d min | Taxa básica $%.2f | Hora $%.2f | Aula: %s | Total $%.2f",
            contract, equipment, time, taxas.getBasicTax(), taxas.getTaxPerHour(), aula ? "Sim ($20)" : "Não", price);
    }
}
