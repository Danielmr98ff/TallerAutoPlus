package org.example.tallerautoplus;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("view/Principal.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Taller AutoPlus");
        stage.getIcons().add(new Image(HelloApplication.class.getResource("img/LogoTaller.png").toExternalForm()));
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}