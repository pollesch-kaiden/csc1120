/*
 * Course: CSC1120
 * Spring 2024
 * Lab 5
 * Name: Kaiden Pollesch
 * Created: 2024/02/19
*/
package polleschk;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;


/**
 * Public class that houses read and write methods for the images.
 * It also holds the methods to find the mean or median of each pixel.
 */
public class MeanImageMedian {

    /**
     * Maximum color value
     */
    public static final int MAX_COLOR = 255;

    /**
     * HARDCODED value
     */
    private static final int HARDCODED = 1297305413;

    @FunctionalInterface
    private interface Transform {
        int apply(int[] array);
    }

    /**
     * generate image takes all the methods and puts them to one place,
     * so we are only calling one method.
     * @param images is the input images array
     * @param operation operation that is supposed to be done, ex. mean
     * @return the image that will be output for the user to save
     */
    public static Image generateImage(Image[] images, String operation) {
        for (int i = 0; i < images.length; i++) {
            if (images[i] == null){
                System.err.println("Input images cannot be null\n "
                        + "Image at " + i + " is null. " + new IllegalArgumentException());
            }
        }
        Image returnImage = null;
        operation = operation.toLowerCase();
        if (operation.equals("mean")) {
            returnImage = applyTransform(images, array ->
                Arrays.stream(array).sum() / array.length);
        } else if (operation.equals("median")) {
            returnImage = applyTransform(images, array -> {
                int median;
                if (array.length % 2 == 0) {
                    int mid1 = array.length / 2 - 1;
                    int mid2 = array.length / 2;
                    median = (array[mid1] + array[mid2]) / 2;
                } else {
                    median = array[array.length / 2];
                }
                return median;
            });
        } else if (operation.equals("max")) {
            returnImage = applyTransform(images, array -> Arrays.stream(array).max().getAsInt());
        } else if (operation.equals("min")) {
            returnImage = applyTransform(images, array -> Arrays.stream(array).min().getAsInt());
        } else if (operation.equals("random")) {
            Random rand = new Random();
            returnImage = applyTransform(images, array -> {
                int randomIndex = rand.nextInt(array.length);
                return array[randomIndex];
            });
        }
        return returnImage;
    }

    /**
     * Method to transform image.
     * @param images input images
     * @param transformation selected transformation;
     * @return return image
     * @throws IllegalArgumentException for any image that will not work
     */
    public static Image applyTransform(Image[] images, Transform transformation)
            throws IllegalArgumentException {
        if (images == null){
            throw new IllegalArgumentException();
        } else if (images.length < 2) {
            System.err.println("Images cannot be less an two " + new IllegalArgumentException());
        }

        for (Image image : images) {
            if (image == null) {
                System.err.println("Images cannot be null " + new IllegalArgumentException());
            }
        }
        WritableImage returnImage = new WritableImage(
                (int) images[0].getWidth(), (int) images[0].getHeight());
        ArrayList<Integer> redValues = new ArrayList<>();
        ArrayList<Integer> greenValues = new ArrayList<>();
        ArrayList<Integer> blueValues = new ArrayList<>();
        int redValue;
        int greenValue;
        int blueValue;
        int redSum;
        int greenSum;
        int blueSum;
        for (int x = 0; x < images[0].getWidth(); x++) {
            for (int y = 0; y < images[0].getHeight(); y++) {
                redValues.clear();
                greenValues.clear();
                blueValues.clear();
                for (Image image : images) {
                    PixelReader reader = image.getPixelReader();
                    int argbValue = reader.getArgb(x, y);

                    redValue = argbToRed(argbValue);
                    greenValue = argbToGreen(argbValue);
                    blueValue = argbToBlue(argbValue);

                    redValues.add(redValue);
                    greenValues.add(greenValue);
                    blueValues.add(blueValue);
                }

                Collections.sort(redValues);
                Collections.sort(greenValues);
                Collections.sort(blueValues);

                int[] redValuesArray = redValues.stream().mapToInt(Integer::intValue).toArray();
                int[] greenValuesArray = greenValues.stream().mapToInt(Integer::intValue).toArray();
                int[] blueValuesArray = blueValues.stream().mapToInt(Integer::intValue).toArray();

                redSum = transformation.apply(redValuesArray);
                greenSum = transformation.apply(greenValuesArray);
                blueSum = transformation.apply(blueValuesArray);

                int newARGBValue = argbToInt(MAX_COLOR, redSum, greenSum, blueSum);
                returnImage.getPixelWriter().setArgb(x, y, newARGBValue);
            }
        }
        return returnImage;
    }




    /**
     * Calculates the median of all the images passed to the method.
     * <br />
     * Each pixel in the output image consists is calculated as the median
     * red, green, and blue components of the input images at the same location.
     * @param inputImages Images to be used as input
     * @return An image containing the median color value for each pixel in the input images
     *
     * @throws RuntimeException Thrown if inputImages or any element of inputImages is null,
     * the length of the array is less than two, or  if any of the input images differ in size.
     * ...
     * @deprecated use {@link #generateImage} instead
     */
    @Deprecated
    public static Image calculateMedianImage(List<Image> inputImages) {
        for (int i = 0; i < inputImages.size(); i++) {
            if (inputImages.get(i) == null){
                System.err.println("Input images cannot be null\n "
                        + "Image at " + i + " is null. " + new IllegalArgumentException());
            }
        }
        int width = (int) inputImages.get(0).getWidth();
        int height = (int) inputImages.get(0).getHeight();

        for (Image image : inputImages) {
            if ((int) image.getWidth() != width || (int) image.getHeight() != height) {
                System.err.println("The input images must have the same dimensions"
                        + new IllegalArgumentException());
            }
        }
        WritableImage medianImage = new WritableImage(width, height);
        int numImages = inputImages.size();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int[] alphaValues = new int[numImages];
                int[] redValues = new int[numImages];
                int[] greenValues = new int[numImages];
                int[] blueValues = new int[numImages];

                for (int i = 0; i < numImages; i++) {
                    int argb = inputImages.get(i).getPixelReader().getArgb(x, y);
                    alphaValues[i] = argbToAlpha(argb);
                    redValues[i] = argbToRed(argb);
                    greenValues[i] = argbToGreen(argb);
                    blueValues[i] = argbToBlue(argb);
                }
                Arrays.sort(alphaValues);
                Arrays.sort(redValues);
                Arrays.sort(greenValues);
                Arrays.sort(blueValues);

                int medianAlpha;
                int medianRed;
                int medianGreen;
                int medianBlue;

                if (inputImages.size() % 2 == 0){
                    int alphaLeft = alphaValues[numImages / 2 -1];
                    int alphaRight = alphaValues[numImages / 2];
                    medianAlpha = (alphaLeft + alphaRight) / 2;
                    int redLeft = redValues[numImages / 2 - 1];
                    int redRight = redValues[numImages / 2];
                    medianRed = (redLeft + redRight) / 2;
                    int greenLeft = redValues[numImages / 2 - 1];
                    int greenRight = redValues[numImages / 2];
                    medianGreen = (greenLeft + greenRight) / 2;
                    int blueLeft = redValues[numImages / 2 - 1];
                    int blueRight = redValues[numImages / 2];
                    medianBlue = (blueLeft + blueRight) / 2;
                } else {
                    medianAlpha = alphaValues[numImages /2];
                    medianRed = redValues[numImages / 2];
                    medianGreen = greenValues[numImages / 2];
                    medianBlue = blueValues[numImages / 2];
                }

                int medianARGB = argbToInt(medianAlpha, medianRed, medianGreen, medianBlue);

                medianImage.getPixelWriter().setArgb(x, y, medianARGB);
            }
        }
        return medianImage;
    }

    /**
     * Calculates the mean of all the images passed to the method.
     * <br />
     * Each pixel in the output image consists is calculated as the average of the
     * red, green, and blue components of the input images at the same location.
     * @param inputImages Images to be used as input
     * @return An image containing the mean color value for each pixel in the input images
     *
     * @throws IllegalArgumentException Thrown if inputImages or any element of inputImages is null,
     * the length of the array is less than two, or  if any of the input images differ in size.
     * @deprecated use {@link #generateImage} instead
     */
    @Deprecated
    public static Image calculateMeanImage(List<Image> inputImages) {
        for (int i = 0; i < inputImages.size(); i++) {
            if (inputImages.get(i) == null){
                System.err.println("Input images cannot be null\n "
                        + "Image at " + i + " is null. " + new IllegalArgumentException());
            }
        }
        int width = (int) inputImages.get(0).getWidth();
        int height = (int) inputImages.get(0).getHeight();

        WritableImage meanImage = new WritableImage(width, height);

        int numImages = inputImages.size();

        for (int y = 0; y < meanImage.getHeight(); y++) {
            for (int x = 0; x < meanImage.getWidth(); x++) {
                int sumAlpha = 0;
                int sumRed = 0;
                int sumGreen = 0;
                int sumBlue = 0;

                for (Image image : inputImages){
                    int argb = image.getPixelReader().getArgb(x, y);
                    sumAlpha += argbToAlpha(argb);
                    sumRed += argbToRed(argb);
                    sumGreen += argbToGreen(argb);
                    sumBlue += argbToBlue(argb);
                }

                int meanAlpha = sumAlpha / numImages;
                int meanRed = sumRed / numImages;
                int meanGreen = sumGreen / numImages;
                int meanBlue = sumBlue /numImages;

                int meanARGB = argbToInt(meanAlpha, meanRed, meanGreen, meanBlue);

                meanImage.getPixelWriter().setArgb(x, y, meanARGB);
            }
        }
        return meanImage;
    }

    /**
     * Reads an image in PPM, png, or jpg format.
     * The method supports the plain PPM (P3), jpg, and png format with 24-bit color
     * and does not support comments in the image file.
     * @param imagePath the path to the image to be read
     * @return An image object containing the image read from the file.
     *
     * @throws IllegalArgumentException Thrown if imagePath is null.
     * @throws IOException Thrown if the image format is
     *                      invalid or there was trouble reading the file.
     */

    public static Image readImage(Path imagePath) throws IOException {
        String fileType = Files.probeContentType(imagePath);
        String stringFileType = imagePath.toString();
        if (stringFileType.endsWith("msoe")){
            return readMSOEImage(imagePath);
        } else if (fileType.equals("image/x-portable-pixmap")){
            return readPPMImage(imagePath);
        } else if (fileType.equals("image/png") || fileType.equals("image/jpeg")) {
            return SwingFXUtils.toFXImage(ImageIO.read(new File(String.valueOf(imagePath))), null);
        } else {
            System.err.println("Image cannot read this file type" + new IllegalArgumentException());
            return null;
        }
    }


    /**
     * Reads an image in PPM format.
     * The method only supports the plain PPM (P3) format with 24-bit color
     * and does not support comments in the image file.
     * @param imagePath the path to the image to be read
     * @return An image object containing the image read from the file.
     *
     * @throws IllegalArgumentException Thrown if imagePath is null.
     */

    private static Image readPPMImage(Path imagePath) {
        try (Scanner scanner = new Scanner(imagePath)) {
            String format = scanner.next();
            if (!(format.equals("P3"))){
                System.err.println("Image format is invalid " + new IOException());
            }
            int width = scanner.nextInt();
            int height = scanner.nextInt();
            int maxValue = scanner.nextInt();

            WritableImage image = new WritableImage(width, height);
            PixelWriter pixelWriter = image.getPixelWriter();

            for (int i = 0; i < height; i++) {
                for (int j = 0; j < width; j++) {
                    int red = scanner.nextInt();
                    int green = scanner.nextInt();
                    int blue = scanner.nextInt();

                    int argb = argbToInt(maxValue, red, green, blue);
                    pixelWriter.setArgb(j, i, argb);
                }
            }
            return image;
        } catch (IOException e) {
            System.out.println("Cannot read the PPM file" + e.getMessage());
            return null;
        }
    }

    private static Image readMSOEImage(Path imagePath) throws IOException {
        WritableImage writableImage;
        PixelWriter pixelWriter;

        int imageLength;
        int imageHeight;

        try (FileInputStream fileIn = new FileInputStream(imagePath.toString())){
            DataInputStream dataIn = new DataInputStream(fileIn);
            dataIn.readInt();

            imageLength = dataIn.readInt();
            imageHeight = dataIn.readInt();

            writableImage = new WritableImage(imageLength, imageHeight);
            pixelWriter = writableImage.getPixelWriter();

            int x = 0;
            int y = 0;
            while (dataIn.available() > 0){
                while (y < imageHeight){
                    int newValue = dataIn.readInt();
                    pixelWriter.setArgb(x, y, newValue);
                    if (x >= imageLength - 1){
                        y++;
                        x = 0;
                    } else {
                        x++;
                    }
                }
            }
        }
        return writableImage;
    }

    /**
     * Writes an image in PPM, png, or jpg format.
     * The method supports the plain PPM (P3), jpg, and png format with 24-bit color
     * and does not support comments in the image file.
     * @param imagePath the path to where the file should be written
     * @param image the image containing the pixels to be written to the file
     *
     * @throws IllegalArgumentException Thrown if imagePath is null.
     * @throws IOException Thrown if the image format is invalid or
     *                     there was trouble reading the file.
     */

    public static void writeImage(Path imagePath, Image image) throws IOException {
        File newImageFile = imagePath.toFile();
        String fileType = Files.probeContentType(imagePath);
        String stringFileType = imagePath.toString();
        if (imagePath == null){
            throw new IllegalArgumentException();
        }
        if (image == null){
            throw new IllegalArgumentException();
        }
        if (stringFileType.endsWith("msoe")){
            writeMSOEImage(imagePath, image);
        } else if (fileType.equals("image/x-portable-pixmap")){
            writePPMImage(imagePath, image);
        } else if (fileType.equals("image/png")) {
            BufferedImage bufferedImage = SwingFXUtils.fromFXImage(image, null);
            ImageIO.write(bufferedImage, "png", newImageFile);
        } else if (fileType.equals("image/jpg") || fileType.equals("image/jpeg")) {
            BufferedImage bufferedImage = SwingFXUtils.fromFXImage(image, null);
            ImageIO.write(bufferedImage, "jpg", newImageFile);
        } else {
            System.err.println("Image cannot be witten to this file type. "
                    + new IllegalArgumentException());
        }
    }

    /**
     * Writes an image in PPM format.
     * The method only supports the plain PPM (P3) format with 24-bit color
     * and does not support comments in the image file.
     * @param imagePath the path to where the file should be written
     * @param image the image containing the pixels to be written to the file
     *
     * @throws IllegalArgumentException Thrown if imagePath is null.
     * @throws IOException Thrown if the image format is invalid or
     *                     there was trouble reading the file.
     */
    private static void writePPMImage(Path imagePath, Image image) throws IOException {
        try(PrintWriter writer = new PrintWriter(Files.newBufferedWriter(imagePath))){
            PixelReader pixelReader = image.getPixelReader();
            int width = (int) image.getWidth();
            int height = (int) image.getHeight();

            writer.println("P3");
            writer.println(width + " " + height);
            writer.println(MAX_COLOR);

            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    int argb = pixelReader.getArgb(x, y);
                    int red = argbToRed(argb);
                    int green = argbToGreen(argb);
                    int blue = argbToBlue(argb);

                    writer.printf("%-4d %-4d %-4d ", red, green, blue);
                }
                writer.println();
            }
        } catch (IOException e){
            System.err.println("Error writing PPM image: " + e.getMessage());
            throw e;
        }
    }

    private static void writeMSOEImage(Path imagePath, Image image) throws IOException {
        try (FileOutputStream fileOutputStream = new FileOutputStream(imagePath.toString())) {
            DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);

            dataOutputStream.writeInt(HARDCODED);
            dataOutputStream.writeInt((int) image.getWidth());
            dataOutputStream.writeInt((int) image.getHeight());

            int x = 0;
            int y = 0;

            while (x < image.getHeight()) {
                dataOutputStream.writeInt(image.getPixelReader().getArgb(x, y));
                if (x >= (int) image.getWidth() - 1) {
                    y++;
                    x = 0;
                } else {
                    x++;
                }
            }
        }
    }

    /**
     * Extract 8-bit Alpha value of color from 32-bit representation of the color in the format
     * described by the INT_ARGB PixelFormat type.
     * @param argb the 32-bit representation of the color
     * @return the 8-bit Alpha value of the color.
     */
    private static int argbToAlpha(int argb) {
        final int bitShift = 24;
        return argb >> bitShift;
    }

    /**
     * Extract 8-bit Red value of color from 32-bit representation of the color in the format
     * described by the INT_ARGB PixelFormat type.
     * @param argb the 32-bit representation of the color
     * @return the 8-bit Red value of the color.
     */
    private static int argbToRed(int argb) {
        final int bitShift = 16;
        final int mask = 0xff;
        return (argb >> bitShift) & mask;
    }

    /**
     * Extract 8-bit Green value of color from 32-bit representation of the color in the format
     * described by the INT_ARGB PixelFormat type.
     * @param argb the 32-bit representation of the color
     * @return the 8-bit Green value of the color.
     */
    private static int argbToGreen(int argb) {
        final int bitShift = 8;
        final int mask = 0xff;
        return (argb >> bitShift) & mask;
    }

    /**
     * Extract 8-bit Blue value of color from 32-bit representation of the color in the format
     * described by the INT_ARGB PixelFormat type.
     * @param argb the 32-bit representation of the color
     * @return the 8-bit Blue value of the color.
     */
    private static int argbToBlue(int argb) {
        final int bitShift = 0;
        final int mask = 0xff;
        return (argb >> bitShift) & mask;
    }

    /**
     * Converts argb components into a single int that represents the argb value of a color.
     * @param a the 8-bit Alpha channel value of the color
     * @param r the 8-bit Red channel value of the color
     * @param g the 8-bit Green channel value of the color
     * @param b the 8-bit Blue channel value of the color
     * @return a 32-bit representation of the color in the format described
     *         by the INT_ARGB PixelFormat type.
     */
    private static int argbToInt(int a, int r, int g, int b) {
        final int alphaShift = 24;
        final int redShift = 16;
        final int greenShift = 8;
        final int mask = 0xff;
        return a << alphaShift | ((r & mask) << redShift) | (g & mask) << greenShift | b & mask;
    }
}
