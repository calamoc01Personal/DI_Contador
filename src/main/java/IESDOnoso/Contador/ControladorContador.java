package IESDOnoso.Contador;

import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;


/**
 * CONTROLADOR del Contador: une la vista (Contador.fxml) con el modelo (ContadorModelo).
 *
 *     Botones "+" y "–" → cambian el modelo.
 *     Modelo → la etiqueta muestra el valor y los botones se desactivan en los límites.
 *     Cada cambio de valor lanza un evento con el valor anterior y el nuevo.
 *
 */
public class ControladorContador {

    // Nodos de la vista (se inyectan por su fx:id)
    @FXML private HBox raiz;
    @FXML private Label lblMensaje;
    @FXML private Label lblValor;
    @FXML private Button btnMenos;
    @FXML private Button btnMas;

    private final ContadorModelo modelo = new ContadorModelo();

    /** FXMLLoader lo llama automáticamente al cargar la vista. */
    @FXML
    private void initialize() {
        lblValor.textProperty().bind(modelo.valorProperty().asString());
        btnMenos.disableProperty().bind(modelo.valorProperty().lessThanOrEqualTo(modelo.minimoProperty()));
        btnMas.disableProperty().bind(modelo.valorProperty().greaterThanOrEqualTo(modelo.maximoProperty()));

        // Evento personalizado: se lanza desde la vista cada vez que cambia el valor
        modelo.valorProperty().addListener((obs, viejo, nuevo) ->
                raiz.fireEvent(new ContadorModelo.ValorCambiadoEvent(viejo.intValue(), nuevo.intValue())));

        // El mensaje se actualiza al recibir el evento
        addOnValorCambiado(e ->
                lblMensaje.setText("Valor: " + e.getValorAnterior() + " → " + e.getValorNuevo()));
    }

    @FXML
    private void incrementar() { modelo.incrementar(); }

    @FXML
    private void decrementar() { modelo.decrementar(); }

    /** Acceso al modelo para fijar valor inicial y límites. */
    public ContadorModelo getModelo() { return modelo; }

    /** Añade un manejador que se ejecuta cada vez que cambia el valor. */
    public void addOnValorCambiado(EventHandler<ContadorModelo.ValorCambiadoEvent> manejador) {
        raiz.addEventHandler(ContadorModelo.ValorCambiadoEvent.VALOR_CAMBIADO, manejador);
    }
}