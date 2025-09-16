/*
 * Course: CSC1120
 * Spring 2024
 * Lab 1
 * Name: Kaiden Pollesch
 * Created: 2024/01/17
*/
package polleschk;

import mocked.Image;
import mocked.PixelReader;
import mocked.PixelWriter;
import mocked.WritableImage;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;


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
     * Calculates the median of all the images passed to the method.
     * <br />
     * Each pixel in the output image consists is calculated as the median
     * red, green, and blue components of the input images at the same location.
     * @param inputImages Images to be used as input
     * @return An image containing the median color value for each pixel in the input images
     *
     * @throws IllegalArgumentException Thrown if inputImages or any element of inputImages is null,
     * the length of the array is less than two, or  if any of the input images differ in size.
     */
    public static Image calculateMedianImage(Image[] inputImages) {
        if (inputImages == null || inputImages.length < 2) {
            throw new IllegalArgumentException("There has to be more than two images");
        }
        int width = (int) inputImages[0].getWidth();
        int height = (int) inputImages[0].getHeight();

        for (Image image : inputImages) {
            if ((int) image.getWidth() != width || (int) image.getHeight() != height) {
                throw new IllegalArgumentException("The input images must " +
                        "have the same dimensions");
            }
        }
        WritableImage medianImage = new WritableImage(width, height);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int[] redValues = new int[inputImages.length];
                int[] greenValues = new int[inputImages.length];
                int[] blueValues = new int[inputImages.length];

                for (int i = 0; i < inputImages.length; i++) {
                    int argb = inputImages[i].getPixelReader().getArgb(x, y);
                    redValues[i] = argbToRed(argb);
                    greenValues[i] = argbToGreen(argb);
                    blueValues[i] = argbToBlue(argb);
                }
                java.util.Arrays.sort(redValues);
                java.util.Arrays.sort(greenValues);
                java.util.Arrays.sort(blueValues);

                int medianRed;
                int medianGreen;
                int medianBlue;

                if (inputImages.length % 2 == 0){
                    int redLeft = redValues[inputImages.length / 2 - 1];
                    int redRight = redValues[inputImages.length / 2];
                    medianRed = (redLeft + redRight) / 2;
                    int greenLeft = redValues[inputImages.length / 2 - 1];
                    int greenRight = redValues[inputImages.length / 2];
                    medianGreen = (greenLeft + greenRight) / 2;
                    int blueLeft = redValues[inputImages.length / 2 - 1];
                    int blueRight = redValues[inputImages.length / 2];
                    medianBlue = (blueLeft + blueRight) / 2;
                } else {
                    medianRed = redValues[inputImages.length / 2];
                    medianGreen = greenValues[inputImages.length / 2];
                    medianBlue = blueValues[inputImages.length / 2];
                }

                int medianARGB = argbToInt(MAX_COLOR, medianRed, medianGreen, medianBlue);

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
     */
    public static Image calculateMeanImage(Image[] inputImages) {
        for (int i = 0; i < inputImages.length; i++) {
            if (inputImages[i] == null){
                throw new IllegalArgumentException("Input images cannot be null\n " +
                        "Image at " + i + " is null.");
            }
        }
        int width = (int) inputImages[0].getWidth();
        int height = (int) inputImages[0].getHeight();

        WritableImage meanImage = new WritableImage(width, height);

        int numImages = inputImages.length;

        for (int y = 0; y < meanImage.getHeight(); y++) {
            for (int x = 0; x < meanImage.getWidth(); x++) {
                int sumRed = 0;
                int sumGreen = 0;
                int sumBlue = 0;

                for (Image image : inputImages){
                    int argb = image.getPixelReader().getArgb(x, y);
                    sumRed += argbToRed(argb);
                    sumGreen += argbToGreen(argb);
                    sumBlue += argbToBlue(argb);
                }

                int meanRed = sumRed / numImages;
                int meanGreen = sumGreen / numImages;
                int meanBlue = sumBlue /numImages;

                int meanARGB = argbToInt(MAX_COLOR, meanRed, meanGreen, meanBlue);

                meanImage.getPixelWriter().setArgb(x, y, meanARGB);
            }
        }
        return meanImage;
    }


    /**
     * Reads an image in PPM format.
     * The method only supports the plain PPM (P3) format with 24-bit color
     * and does not support comments in the image file.
     * @param imagePath the path to the image to be read
     * @return An image object containing the image read from the file.
     *
     * @throws IllegalArgumentException Thrown if imagePath is null.
     * @throws IOException Thrown if the image format is
     *                      invalid or there was trouble reading the file.
     */

    public static Image readPPMImage(Path imagePath) throws IOException {
        try (Scanner scanner = new Scanner(imagePath)) {
            String format = scanner.next();
            if (!(format.equals("P3"))){
                throw new IOException("Image format is invalid");
            }
            int width = scanner.nextInt();
            int height = scanner.nextInt();
            //It says checkstyle error, but It has to be there,
            // otherwise red in Pixel one will always be 255
            int maxValue = scanner.nextInt();

            WritableImage image = new WritableImage(width, height);
            PixelWriter pixelWriter = image.getPixelWriter();

            for (int i = 0; i < height; i++) {
                for (int j = 0; j < width; j++) {
                    int red = scanner.nextInt();
                    int green = scanner.nextInt();
                    int blue = scanner.nextInt();

                    int argb = argbToInt(MAX_COLOR, red, green, blue);
                    pixelWriter.setArgb(j, i, argb);
                }
            }
            return image;
        } catch (IOException e) {
            System.out.println("Cannot read the PPM file" + e.getMessage());
            return null;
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
    public static void writePPMImage(Path imagePath, Image image) throws IOException {
        if (imagePath == null){
            throw new IllegalArgumentException("Image path does not exist");
        }
        if (image == null){
            throw new IllegalArgumentException("Image does not exist");
        }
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
