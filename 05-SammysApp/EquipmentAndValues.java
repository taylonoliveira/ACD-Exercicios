public enum EquipmentAndValues {
    ONE("Jet ski", 50, 30), TWO("Barco pontão", 40, 30), THREE("Barco a remo", 15, 20),
    FOUR("Canoa", 12, 20), FIVE("Caiaque", 10, 20), SIX("Cadeira de praia", 2, 5),
    SEVEN("Guarda-sol", 1, 5), EIGHT("Gazebo", 3, 7);
    private String description;
    private double basicTax, taxPerHour;
    EquipmentAndValues(String description, double basicTax, double taxPerHour) {
        this.description = description; this.basicTax = basicTax; this.taxPerHour = taxPerHour;
    }
    public String getDescription() { return description; }
    public double getBasicTax() { return basicTax; }
    public double getTaxPerHour() { return taxPerHour; }
    public boolean canHaveLesson() { return ordinal() < 5; }
}
