
package view;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VentanaPrincipal extends Application {
    @Override
    public void start(Stage primaryStage) {
        Label titulo = new Label("Simulador de Finanzas");
        Button agregar = new Button("Agregar Transacción");

        VBox layout = new VBox(10, titulo, agregar);
        Scene scene = new Scene(layout, 400, 300);

        primaryStage.setTitle("Finanzas Personales");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}