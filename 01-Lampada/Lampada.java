public class Lampada {
    private boolean acesa;
    private Bateria bateria;
    public Lampada(Bateria bateria) { this.bateria = bateria; }
    public void atualizarEstado(boolean ligado) {
        // Só gasta energia quando passa de apagada para acesa.
        if (!ligado) acesa = false;
        else if (!acesa && bateria.temEnergia()) {
            bateria.consumir();
            acesa = true;
        }
    }
    public boolean isAcesa() { return acesa; }
}
