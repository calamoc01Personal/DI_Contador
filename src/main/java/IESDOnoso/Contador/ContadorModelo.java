package IESDOnoso.Contador;



import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ReadOnlyIntegerProperty;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.event.Event;
import javafx.event.EventType;

/**
 * MODELO del Contador: guarda el valor y los límites mínimo/máximo.
 * El valor nunca puede salir del rango [minimo, maximo].
 */
public class ContadorModelo {

    private final IntegerProperty minimo = new SimpleIntegerProperty(0);
    private final IntegerProperty maximo = new SimpleIntegerProperty(10);
    private final ReadOnlyIntegerWrapper valor = new ReadOnlyIntegerWrapper(0);

    public ContadorModelo() {
        // Si cambian los límites, el valor se reajusta para seguir dentro
        minimo.addListener((obs, viejo, nuevo) -> setValor(getValor()));
        maximo.addListener((obs, viejo, nuevo) -> setValor(getValor()));
    }

    /** Fija los límites y el valor inicial de una vez. */
    public void configurar(int valorInicial, int min, int max) {
        setMinimo(min);
        setMaximo(max);
        setValor(valorInicial);
    }

    public void incrementar() { setValor(getValor() + 1); }
    public void decrementar() { setValor(getValor() - 1); }

    // ---------- valor (solo se cambia con setValor, que respeta los límites) ----------
    public int getValor() { return valor.get(); }
    public void setValor(int nuevo) { valor.set(Math.max(getMinimo(), Math.min(getMaximo(), nuevo))); }
    public ReadOnlyIntegerProperty valorProperty() { return valor.getReadOnlyProperty(); }

    // ---------- mínimo ----------
    public int getMinimo() { return minimo.get(); }
    public void setMinimo(int min) { minimo.set(min); }
    public IntegerProperty minimoProperty() { return minimo; }

    // ---------- máximo ----------
    public int getMaximo() { return maximo.get(); }
    public void setMaximo(int max) { maximo.set(max); }
    public IntegerProperty maximoProperty() { return maximo; }

    /**
     * EVENTO PERSONALIZADO que se lanza cuando el valor del contador cambia.
     * Lleva el valor anterior y el nuevo.
     */
    public static class ValorCambiadoEvent extends Event {

        public static final EventType<ValorCambiadoEvent> VALOR_CAMBIADO =
                new EventType<>(Event.ANY, "VALOR_CAMBIADO");

        private final int valorAnterior;
        private final int valorNuevo;

        public ValorCambiadoEvent(int valorAnterior, int valorNuevo) {
            super(VALOR_CAMBIADO);
            this.valorAnterior = valorAnterior;
            this.valorNuevo = valorNuevo;
        }

        public int getValorAnterior() { return valorAnterior; }
        public int getValorNuevo() { return valorNuevo; }
    }
}
