public class Truck extends Vehicle {
    private double cargoCap;
    public Truck(int passengers, double fuelCap, double mpg, double cargoCap) {
        // A parte de veículo fica por conta do construtor da classe pai.
        super(passengers, fuelCap, mpg);
        this.cargoCap = cargoCap;
    }
    public double getCargoCap() { return cargoCap; }
    public void setCargoCap(double cargoCap) { this.cargoCap = cargoCap; }
    public String toString() { return super.toString() + ", carga: " + cargoCap; }
}
