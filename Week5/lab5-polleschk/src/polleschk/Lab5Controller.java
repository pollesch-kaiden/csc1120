/*
 * Course: CSC1120
 * Spring 2024
 * Lab 5
 * Name: Kaiden Pollesch
 * Created: 2024/02/19
 */

package polleschk;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Public class Lab3Controller that controls the whole GUI
 */
public class Lab5Controller {
    private static final int INITIALARRAYCAPACITY = 10;
    private static Image resultImage;
    private static List<Image> inputImages = new ArrayList<>(INITIALARRAYCAPACITY);
    private static int numImages = 0;

    @FXML
    private ImageView showImage;
    @FXML
    private Text inputImagePaths;
    @FXML
    private Text statusText;

    /**
     * AddImage() will open file explorer to add an image to calculate mean or median
     */
    public void addImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Add Image File");
        File rootDirectory = Path.of("images/").toFile();
        fileChooser.setInitialDirectory(rootDirectory);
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
                numImages++;
            } catch (IOException e) {
                System.err.println("There was an error reading the file: " + e);
                callAlert("Wrong File Type!");
            } catch (RuntimeException e) {
                System.err.println("The image was formatted improperly");
                callAlert("The image was formatted improperly ");
            }
        }
    }

    /**
     * Will calculate mean when mean button is pressed.
     */

    public void calcMean() {
        Image[] images = new Image[numImages];
        callAlert("Not enough images");
        checkDimensions(images);

        resultImage = MeanImageMedian.generateImage(images, "median");
        showImage.setImage(resultImage);
        statusText.setText("Success, Mean has been calculated");
    }

    /**
     * Will calculate median when the median button is pressed.
     */
    public void calcMedian() {
        Image[] images = new Image[numImages];
        callAlert("Not enough images");
        checkDimensions(images);

        resultImage = MeanImageMedian.generateImage(images, "mean");
        showImage.setImage(resultImage);
        statusText.setText("Success, Median has been calculated");
    }

    /**
     * Will open file explorer and given the option to save the transformed image as a new file.
     */
    public void saveFileAs() {
        FileChooser fileChooser = new FileChooser();
        File rootDirectory = Path.of("images/").toFile();
        fileChooser.setInitialDirectory(rootDirectory);
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("PNG Files", "*.png"),
                new FileChooser.ExtensionFilter("JPEG Files", "*.jpg", "*.jpeg"),
                new FileChooser.ExtensionFilter("MSOE files", "*.msoe")
        );
        File file = fileChooser.showSaveDialog(showImage.getScene().getWindow());
        if (file != null) {
            try {
                String filePath = file.getPath();
                MeanImageMedian.writeImage(Paths.get(filePath), resultImage);
            } catch (IOException e) {
                System.err.println("There was an error writing the file: " + e);
            }
        }
    }

    /**
     * calculate the max of each pixel
     */

    public void calcMax() {
        Image[] images = new Image[numImages];
        callAlert("Not enough images");
        checkDimensions(images);

        resultImage = MeanImageMedian.generateImage(images, "max");
        showImage.setImage(resultImage);
        statusText.setText("Success, Max Image has been calculated");
    }
    /**
     * calculate the min of each pixel
     */

    public void calcMin() {
        Image[] images = new Image[numImages];
        callAlert("Not enough images");
        checkDimensions(images);

        resultImage = MeanImageMedian.generateImage(images, "min");
        showImage.setImage(resultImage);
        statusText.setText("Success, Min Image has been calculated");
    }
    /**
     * calculate a random value of each pixel
     */

    public void calcRandom() {
        Image[] images = new Image[numImages];
        callAlert("Not enough images");
        checkDimensions(images);

        resultImage = MeanImageMedian.generateImage(images, "random");
        showImage.setImage(resultImage);
        statusText.setText("Success, Random" +
                " Image has been calculated");
    }

    /**
     * Will throw an aller on screen saying something is off
     * @param errorMessage the error message shown
     */
    public void callAlert(String errorMessage){
        if (numImages < 2) {
            Alert alert = new Alert(Alert.AlertType.ERROR, errorMessage);
            alert.show();
        }
    }

    private void checkDimensions(Image[] images){
        for (int i = 0; i < numImages; i++) {
            images[i] = inputImages.get(i);
            double width = images[0].getWidth();
            double height = images[0].getHeight();

            if (images[i].getWidth() != width || images[i].getHeight() != height){
                callAlert("Dimensions of all images are not the same");
            }
        }
    }
}
