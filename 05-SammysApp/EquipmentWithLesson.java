public class EquipmentWithLesson extends Equipment {
    private Lesson lesson;
    public EquipmentWithLesson(int id) {
        super(id);
        if (!getEquipmentAndValues().canHaveLesson()) throw new InvalidEquipmentException(id, "EquipmentWithLesson");
    }
    public void setHasLesson(boolean hasLesson) {
        lesson = hasLesson ? new Lesson(this) : null;
    }
    public double getValue(int time) {
        // A aula só entra no preço quando o cliente pede.
        return basicValue(time) + (lesson == null ? 0 : lesson.getValue());
    }
    public boolean hasLesson() { return lesson != null; }
}
