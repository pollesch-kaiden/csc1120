/*
 * Course: CSC1120
 * Spring 2024
 * Lab 7
 * Name: Kaiden Pollesch
 * Created: 2024/02/21
 */
package polleschk;


import javafx.application.Application;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.image.WritableImage;
import javafx.stage.Stage;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/**
 * Class the holds and contains the main method
 */
public class BenchmarkerFX extends Application {

    public void start(Stage stage) {
        final Map<String, String> params = getParameters().getNamed();
        final String implementation = params.get("implementation");
        final String operation = params.get("operation");
        final int startSize = Integer.parseInt(params.get("startSize"));
        final int multiplier = Integer.parseInt(params.get("multiplier"));
        final int numberOfSamples = Integer.parseInt(params.get("numberOfSamples"));
        final String output = params.get("output");

        long[] benchmarkData = ListBenchmark.runBenchmarks(implementation, operation,
                startSize, multiplier, numberOfSamples);
        long[] returnLongArray = new long[numberOfSamples];
        int currentSize = startSize;

        for (int i = 0; i < numberOfSamples; i++) {
            currentSize *= multiplier;
            returnLongArray[i] = currentSize;
        }

        LineChart<Number, Number> lineChart = generateLineChart(implementation, operation);
        XYChart.Series<Number, Number> graphChart = makeSeries(
                implementation, returnLongArray, benchmarkData);
        lineChart.getData().add(graphChart);


        Scene scene = new Scene(lineChart);
        stage.setScene(scene);
        stage.setTitle("Graph for " + operation + " on the data structure " + implementation);
        stage.show();
        try {
            saveChartAsPNG(output, scene);
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Saving Plot");
            alert.setContentText(e.getMessage());
            alert.show();
        }

    }

    /**
     * GenerateLineChart method to generate the line chart
     * @param implementation the list that is being operated on
     * @param operation the method being tested
     * @return a line chart
     */

    private static LineChart<Number, Number> generateLineChart(
            String implementation, String operation) {
        final NumberAxis xAxis = new NumberAxis();
        final NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("List Size");
        yAxis.setLabel("Time (ns)");
        final LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle(implementation + " " + operation + " Benchmark");
        lineChart.setAnimated(false);
        return lineChart;
    }

    /**
     * Creates a new series for an XYChart with provided data points.
     * Each data point consists of x and y coordinates.
     * @param lineName The name of the series.
     * @param xAxis An array of long values representing the x-axis data points.
     * @param yAxis An array of long values representing the y-axis data points.
     * @return A new XYChart.Series< Number, Number> object containing the provided data.
     */
    public static XYChart.Series<Number, Number> makeSeries(
            String lineName, long[] xAxis, long[] yAxis) {
        XYChart.Series<Number, Number> returnSeries = new XYChart.Series<>();
        returnSeries.setName(lineName);
        for (int i = 0; i < xAxis.length; i++) {
            returnSeries.getData().add(new XYChart.Data<>(xAxis[i], yAxis[i]));
        }
        return returnSeries;
    }

    /**
     * saveChartAsPNG method that takes the xy chart and saves it as a png file
     * @param fileName is the filename that it is given to the file
     * @param scene the GUI scene that is being outputted
     * @throws IOException exception if it cannot be saved.
     */

    private void saveChartAsPNG(String fileName, Scene scene) throws IOException {
        WritableImage image = scene.snapshot(null);
        File file = new File(fileName);
        ImageIO.write(SwingFXUtils.fromFXImage(image, null), "PNG", file);
    }
}