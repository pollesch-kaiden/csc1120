package polleschk;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;

public class MultiSeriesLineChart extends Application {

    @Override
    public void start(Stage stage) {
        // Define the axes
        NumberAxis xAxis = new NumberAxis();
        NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("X");
        yAxis.setLabel("Y");

        // Create the line chart
        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Multi Series Line Chart");

        // Create series and add data
        XYChart.Series<Number, Number> series1 = new XYChart.Series<>();
        series1.setName("Series 1");
        series1.getData().add(new XYChart.Data<>(1, 2));
        series1.getData().add(new XYChart.Data<>(2, 3));
        series1.getData().add(new XYChart.Data<>(3, 4));

        XYChart.Series<Number, Number> series2 = new XYChart.Series<>();
        series2.setName("Series 2");
        series2.getData().add(new XYChart.Data<>(1, 3));
        series2.getData().add(new XYChart.Data<>(2, 4));
        series2.getData().add(new XYChart.Data<>(3, 5));

        // Add series to the line chart
        lineChart.getData().add(series1);
        lineChart.getData().add(series2);

        // Enable legend
        lineChart.setLegendVisible(true);

        // Create scene and set it to the stage
        Scene scene = new Scene(lineChart, 600, 400);
        stage.setScene(scene);
        stage.setTitle("Multi Series Line Chart Example");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
