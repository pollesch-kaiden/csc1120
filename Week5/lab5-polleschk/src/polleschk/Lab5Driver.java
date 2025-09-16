/*
 * Course: CSC1120
 * Spring 2024
 * Lab 5
 * Name: Kaiden Pollesch
 * Created: 2024/02/19
 */

package polleschk;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * The main entry point for the Lab3 application.
 * Extends the Application class to provide the JavaFX application lifecycle management.
 */
public class Lab5Driver extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("showImage.fxml"));
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Java Image Merger");
        stage.show();

    }
}
