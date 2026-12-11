public abstract class Equipment implements Constants {
    private int type;
    private String description;
    private EquipmentAndValues equipmentAndValues;
    public Equipment(int id) {
        if (id < 1 || id > 8) throw new InvalidEquipmentException(id, "Equipment");
        type = id;
        equipmentAndValues = EquipmentAndValues.values()[id-1];
        description = equipmentAndValues.getDescription();
    }
    public abstract double getValue(int time);
    protected double basicValue(int time) {
        // Converte minutos em horas, sem cortar a parte fracionária.
        return equipmentAndValues.getBasicTax() + equipmentAndValues.getTaxPerHour() * time / (double) MINUTESPERHOUR;
    }
    public EquipmentAndValues getEquipmentAndValues() { return equipmentAndValues; }
    public String getDescription() { return description; }
    public int getType() { return type; }
    public String toString() { return description; }
}
