/*
 * Course: CSC1120
 * Spring 2024
 * Lab 1
 * Name: Kaiden Pollesch
 * Created: 2024/01/24
 */
package polleschk;

import javafx.scene.image.Image;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

/**
 * The driver class for Lab1, where the code will be executed.
 */
public class Lab1 {
    public static void main(String[] args) {
        String operationChoice;
        try {
            Scanner scanner = new Scanner(System.in);
            do {
                System.out.println("Would you like to find the median or mean (all lowercase)");
                operationChoice = scanner.nextLine().toLowerCase();
            } while (!(operationChoice.equals("mean") || operationChoice.equals("median")));

            System.out.println("Specify Output file path and file name - e.g., images/output.ppm");
            String fileOutputName = scanner.nextLine();

            System.out.println("How many files would you like to input? " +
                    "— e.g., images/input1.ppm images/input2.ppm...");
            String imagesInput = scanner.nextLine();
            String[] imageArr = imagesInput.split(" ");

            Image[] inputImages = new Image[imageArr.length];
            for (int i = 0; i < imageArr.length; i++) {
                inputImages[i] = MeanImageMedian.readImage(Paths.get(imageArr[i]));
            }

            Image resultImage;
            if (operationChoice.equals("mean")){
                resultImage = MeanImageMedian.calculateMeanImage(inputImages);
            } else {
                resultImage = MeanImageMedian.calculateMedianImage(inputImages);
            }

            MeanImageMedian.writeImage(Paths.get(fileOutputName), resultImage);

            System.out.println("The image conversion was successful!");

        } catch (IOException | IllegalArgumentException e) {
            System.err.println("There was an Error: " + e.getMessage());
        }
    }
}
