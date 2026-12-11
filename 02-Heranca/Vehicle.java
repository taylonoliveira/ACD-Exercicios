public class Vehicle {
    private int passengers;
    private double fuelCap, mpg;
    public Vehicle(int passengers, double fuelCap, double mpg) {
        setPassengers(passengers); setFuelCap(fuelCap); setMpg(mpg);
    }
    public int getPassengers() { return passengers; }
    public void setPassengers(int passengers) { this.passengers = passengers; }
    public double getFuelCap() { return fuelCap; }
    public void setFuelCap(double fuelCap) { this.fuelCap = fuelCap; }
    public double getMpg() { return mpg; }
    public void setMpg(double mpg) { this.mpg = mpg; }
    public double range() { return fuelCap * mpg; }
    public String toString() { return "Passageiros: " + passengers + ", autonomia (milhas): " + range(); }
}
