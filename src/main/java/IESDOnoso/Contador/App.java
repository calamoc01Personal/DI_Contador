package IESDOnoso.Contador;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;

/**
 *
 * Aplicación que muestra el componente Contador.
 * Carga la vista (Contador.fxml), configura el modelo y escucha el evento personalizado.
 */
public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader loader = new FXMLLoader(App.class.getResource("Contador.fxml"));
        Parent contador = loader.load();
        ControladorContador controlador = loader.getController();

        controlador.getModelo().configurar(0, 0, 10);

        VBox raiz = new VBox(20, contador);
        raiz.setAlignment(Pos.CENTER);
        raiz.setPadding(new Insets(20));

        stage.getIcons().add(new Image(App.class.getResourceAsStream("/icons/icono.png")));

        stage.setTitle("Componente Contador");
        stage.setScene(new Scene(raiz, 360, 200));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}