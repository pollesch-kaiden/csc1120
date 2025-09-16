/*
 * Course: CSC1120
 * Spring 2024
 * Lab 1
 * Name: Kaiden Pollesch
 * Created: 2024/01/24
 */

package polleschk;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * The driver class for Lab2, where the code will be executed.
 * As well as displayed into a GUI.
 */
public class Lab2 extends Application {
    private static Image resultImage;
    public static void main(String[] args) throws IOException {
        String operationChoice;
        if (!(args.length == 0)) {
            try {

                operationChoice = args[0];
                String outputFile = args[1];
                Image[] inputImages = new Image[args.length - 3];
                for (int i = 0; i < args.length - 3; i++) {
                    inputImages[i] = MeanImageMedian.readImage(Paths.get(args[i + 2]));
                }
                if (operationChoice.equals("mean")) {
                    resultImage = MeanImageMedian.calculateMeanImage(inputImages);
                } else {
                    resultImage = MeanImageMedian.calculateMedianImage(inputImages);
                }
                MeanImageMedian.writeImage(Paths.get(outputFile), resultImage);

                System.out.println("The image conversion was successful!");
            } catch (NoSuchElementException e){
                System.err.println("There was an Error in one of the files: " + e.getMessage());

            } catch (IllegalArgumentException e) {
                System.err.println("There was an Error: " + e.getMessage());

            }

        } else {

            try {
                Scanner scanner = new Scanner(System.in);
                do {
                    System.out.println("Would you like to find the median or mean (all lowercase)");
                    operationChoice = scanner.nextLine().toLowerCase();
                } while (!(operationChoice.equals("mean") || operationChoice.equals("median")));

                System.out.println("Specify Output file path and file name " +
                        "- e.g., images/output.ppm");
                String fileOutputName = scanner.nextLine();

                System.out.println("How many files would you like to input? " +
                        "— e.g., images/input1.ppm images/input2.ppm...");
                String imagesInput = scanner.nextLine();
                String[] imageArr = imagesInput.split(" ");

                Image[] inputImages = new Image[imageArr.length];
                for (int i = 0; i < imageArr.length; i++) {
                    inputImages[i] = MeanImageMedian.readImage(Paths.get(imageArr[i]));
                }

                if (operationChoice.equals("mean")) {
                    resultImage = MeanImageMedian.calculateMeanImage(inputImages);
                } else {
                    resultImage = MeanImageMedian.calculateMedianImage(inputImages);
                }

                MeanImageMedian.writeImage(Paths.get(fileOutputName), resultImage);

                System.out.println("The image conversion was successful!");
            } catch (NoSuchElementException e){
                System.err.println("There was an Error in one of the files: " + e.getMessage());
            } catch (IOException | IllegalArgumentException e) {
                System.err.println("There was an Error: " + e.getMessage());
            }
        }
        launch(Lab2.class);
    }
    @Override
    public void start(Stage stage) {
        ImageView imageView = new ImageView(resultImage);
        HBox hb = new HBox(imageView);
        Scene scene = new Scene(hb);
        stage.setScene(scene);
        stage.setTitle("Display Picture");
        stage.show();
    }

}
