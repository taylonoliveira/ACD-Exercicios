public class Bateria {
    private int carga;
    public Bateria(int carga) {
        if (carga < 0) throw new IllegalArgumentException("Carga negativa");
        this.carga = carga;
    }
    public boolean temEnergia() { return carga > 0; }
    public void consumir() {
        // Não deixa a carga ficar negativa.
        if (temEnergia()) carga--;
    }
    public int getCarga() { return carga; }
}
