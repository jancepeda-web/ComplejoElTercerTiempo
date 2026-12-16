package cl.duoc.complejoeltercertiempo;

import cl.duoc.complejoeltercertiempo.conexion.ConexionDB;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        ConexionDB.inicializarBaseDatos();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("vista/MainView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 550);
        stage.setTitle("Complejo Deportivo El Tercer Tiempo");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
