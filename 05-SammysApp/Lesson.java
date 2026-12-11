public class Lesson {
    private Equipment equipment;
    private static final double VALUE = 20;
    public Lesson(Equipment equipment) { this.equipment = equipment; }
    public double getValue() { return VALUE; }
    public Equipment getEquipment() { return equipment; }
}
