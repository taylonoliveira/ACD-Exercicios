import java.util.ArrayList;
import java.util.List;

public class Interruptor {
    private List<Lampada> lampadasConectadas = new ArrayList<>();
    private boolean ligado;
    public void adicionarLampada(Lampada l) {
        if (!lampadasConectadas.contains(l)) {
            lampadasConectadas.add(l);
            l.atualizarEstado(ligado);
        }
    }
    public void ligar() { ligado = true; notificarLampadas(); }
    public void desligar() { ligado = false; notificarLampadas(); }
    private void notificarLampadas() {
        // O interruptor avisa todas as lâmpadas que estão ligadas a ele.
        for (Lampada l : lampadasConectadas) l.atualizarEstado(ligado);
    }
}
