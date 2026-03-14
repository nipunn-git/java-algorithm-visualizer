package ui;

import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.VBox;

public class ComplexityGraphPanel extends VBox {

    private LineChart<Number,Number> chart;
    private XYChart.Series<Number,Number> series;

    public ComplexityGraphPanel(){

        NumberAxis xAxis = new NumberAxis();
        NumberAxis yAxis = new NumberAxis();

        xAxis.setLabel("Input Size (n)");
        yAxis.setLabel("Operations");

        chart = new LineChart<>(xAxis,yAxis);

        chart.setCreateSymbols(false);
        chart.setLegendVisible(false);

        series = new XYChart.Series<>();

        chart.getData().add(series);

        getChildren().add(chart);

        setStyle("-fx-background-color:#0f172a;");
    }

    public void updateGraph(String algorithm){

        series.getData().clear();

        for(int n=1;n<=50;n++){

            double operations=0;

            switch(algorithm){

                case "Bubble Sort":
                case "Selection Sort":
                    operations = n*n;
                    break;

                case "Linear Search":
                    operations = n;
                    break;

                case "Binary Search":
                    operations = Math.log(n)/Math.log(2);
                    break;
            }

            series.getData().add(new XYChart.Data<>(n,operations));
        }
    }
}