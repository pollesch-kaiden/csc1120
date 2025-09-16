/*
 * Course: CSC1120
 * Spring 2024
 * Lab 11
 * Name: Kaiden Pollesch
 * Created: 4/3/24
 */
package polleschk.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Driver class to open GUI
 */
public class Driver extends Application {
    private static final int HEIGHT = 730;
    private static final int WIDTH = 500;

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("lab14GUI.fxml"));
        stage.setScene(new Scene(root, WIDTH, HEIGHT));
        stage.show();
    }
}
