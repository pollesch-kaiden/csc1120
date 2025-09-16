/*
 * Course: CSC1120
 * Spring 2024
 * Lab 3
 * Name: Kaiden Pollesch
 * Created: 2024/02/01
 */

package polleschk;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Public class Lab3Controller that controls the whole GUI
 */
public class Lab3Controller {
    private static int initialArrayListCapacity = 10;
    private static Image resultImage;
    private static List<Image> inputImages = new ArrayList<>(initialArrayListCapacity);
    private static int numImages = 0;

    @FXML
    private Button addImageButton;
    @FXML
    private Button meanButton;
    @FXML
    private Button medianButton;
    @FXML
    private Button saveAsButton;
    @FXML
    private ImageView showImage;
    @FXML
    private Text inputImagePaths;
    @FXML
    private Text statusText;

    /**
     * Sets up the action event handler for adding an image.
     * When the add image button is pressed, it invokes the addButtonPressed method.
     */
    public void addImage() {
        addImageButton.setOnAction(this :: addButtonPressed);
    }

    private void addButtonPressed(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Add Image File");
        File selectedFile = fileChooser.showOpenDialog(null);
        if (selectedFile != null) {
            String imagePath = selectedFile.getPath();
            String currentText = inputImagePaths.getText();
            if (numImages == 0){
                inputImagePaths.setText(imagePath);
            } else {
                inputImagePaths.setText(currentText + '\n' + imagePath);
            }
            String inputFileTextContent = inputImagePaths.getText();
            String[] imagePathArr = inputFileTextContent.split("\n");
            try {
                inputImages.add(MeanImageMedian.readImage(Paths.get(imagePathArr[numImages])));
            } catch (IOException e) {
                System.err.println("There was an error reading the file: " + e);

            }

            numImages++;
        }
    }

    /**
     * Sets up the action event handler for calculating the mean.
     * When the mean button is pressed, it invokes the meanButtonPressed method.
     */
    public void calcMean() {
        meanButton.setOnAction(this :: meanButtonPressed);
    }

    private void meanButtonPressed(ActionEvent actionEvent) {
        resultImage = MeanImageMedian.calculateMeanImage(inputImages);
        showImage.setImage(resultImage);
        statusText.setText("Success, Mean has been calculated");

    }

    /**
     * Sets up the action event handler for calculating the median.
     * When the median button is pressed, it invokes the medianButtonPressed method.
     */
    public void calcMedian() {
        medianButton.setOnAction(this :: medianButtonPressed);
    }

    private void medianButtonPressed(ActionEvent actionEvent) {
        resultImage = MeanImageMedian.calculateMedianImage(inputImages);
        showImage.setImage(resultImage);
        statusText.setText("Success, Median has been calculated");
    }

    /**
     * Sets up the action event handler for saving a file with a new name.
     * When the "Save As" button is pressed, it invokes the saveFileButtonPressed method.
     */
    public void saveFileAs() {
        saveAsButton.setOnAction(this :: saveFileButtonPressed);
    }

    private void saveFileButtonPressed(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("PNG Files", "*.png"),
                new FileChooser.ExtensionFilter("JPEG Files", "*.jpg", "*.jpeg")
        );
        File file = fileChooser.showSaveDialog(saveAsButton.getScene().getWindow());
        if (file != null) {
            try {
                String filePath = file.getPath();
                MeanImageMedian.writeImage(Paths.get(filePath), resultImage);
            } catch (IOException e) {
                System.err.println("There was an error writing the file: " + e);
            }
        }
    }

}
