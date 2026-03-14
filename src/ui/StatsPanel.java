package ui;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class StatsPanel extends VBox {

    private Label swapsLabel;
    private Label comparisonsLabel;
    private Label stepsLabel;
    private Label complexityLabel;

    public StatsPanel(){

        setPadding(new Insets(15));
        setSpacing(10);

        setStyle("-fx-background-color:#0f172a; -fx-background-radius:15;");

        Label title = new Label("Stats");

        title.setTextFill(Color.web("#38bdf8"));
        title.setFont(Font.font(16));

        swapsLabel = createLabel("Swaps: 0");
        comparisonsLabel = createLabel("Comparisons: 0");
        stepsLabel = createLabel("Steps: 0");
        complexityLabel = createLabel("Complexity: -");

        getChildren().addAll(
                title,
                swapsLabel,
                comparisonsLabel,
                stepsLabel,
                complexityLabel
        );
    }

    private Label createLabel(String text){

        Label label = new Label(text);

        label.setTextFill(Color.WHITE);
        label.setFont(Font.font(13));

        return label;
    }

    public void updateStats(int swaps,int comparisons,String complexity){

        swapsLabel.setText("Swaps: "+swaps);
        comparisonsLabel.setText("Comparisons: "+comparisons);
        complexityLabel.setText("Complexity: "+complexity);
    }

    public void updateSteps(int step){

        stepsLabel.setText("Steps: "+step);
    }
}