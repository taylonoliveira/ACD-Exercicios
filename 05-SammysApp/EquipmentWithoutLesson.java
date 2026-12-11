public class EquipmentWithoutLesson extends Equipment {
    public EquipmentWithoutLesson(int id) {
        super(id);
        if (getEquipmentAndValues().canHaveLesson()) throw new InvalidEquipmentException(id, "EquipmentWithoutLesson");
    }
    public double getValue(int time) { return basicValue(time); }
}
