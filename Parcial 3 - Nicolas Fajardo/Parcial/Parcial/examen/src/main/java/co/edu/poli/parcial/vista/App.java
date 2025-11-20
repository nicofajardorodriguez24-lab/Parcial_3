package co.edu.poli.parcial.vista;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Clase principal de la aplicación JavaFX.
 *
 * <p>Se encarga de iniciar la interfaz gráfica cargando el archivo FXML
 * correspondiente, crear la escena y mostrar la ventana principal.</p>
 *
 * <p>Incluye métodos utilitarios para cambiar dinámicamente la vista
 * cargando diferentes archivos FXML.</p>
 *
 * @author
 *     Nicolás Fajardo
 */
public class App extends Application {

    /** Escena principal de la aplicación */
    private static Scene scene;

    /**
     * Método de inicio de JavaFX.
     * <p>Carga la vista definida en {@code formulario.fxml},
     * configura la ventana principal y la muestra en pantalla.</p>
     *
     * @param stage ventana principal proporcionada por JavaFX
     * @throws IOException si el archivo FXML no se puede cargar
     */
    @Override
    public void start(Stage stage) throws IOException {
        AnchorPane root = FXMLLoader.load(
                getClass().getResource("/co/edu/poli/parcial/vista/formulario.fxml")
        );

        scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Gestión de Productos");
        stage.show();
    }

    /**
     * Cambia el contenido de la escena actual cargando un nuevo archivo FXML.
     *
     * @param fxml nombre del archivo FXML sin extensión
     * @throws IOException si el archivo no se encuentra o no puede cargarse
     */
    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * Carga un archivo FXML y devuelve su nodo raíz.
     *
     * @param fxml nombre del archivo FXML sin extensión
     * @return nodo raíz del FXML cargado
     * @throws IOException si ocurre un error durante la carga
     */
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return loader.load();
    }

    /**
     * Método principal que inicia la aplicación JavaFX.
     *
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        launch();
    }
}
