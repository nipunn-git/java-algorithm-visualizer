package ui;

import animation.AnimationController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VisualizerApp extends Application {

    @Override
    public void start(Stage stage){

        ArrayCanvas canvas = new ArrayCanvas();

        StatsPanel stats = new StatsPanel();
        ExplanationPanel explanation = new ExplanationPanel();
        PseudoCodePanel pseudo = new PseudoCodePanel();
        ComplexityGraphPanel graph = new ComplexityGraphPanel();

        AnimationController controller =
                new AnimationController(canvas,stats,explanation,pseudo,graph);

        ControlPanel controls = new ControlPanel(controller);

        VBox rightPanel = new VBox();
        rightPanel.setSpacing(15);

        rightPanel.getChildren().addAll(
                stats,
                graph,
                explanation
        );

        BorderPane root = new BorderPane();

        root.setCenter(canvas);
        root.setLeft(pseudo);
        root.setRight(rightPanel);
        root.setBottom(controls);

        root.setStyle("-fx-background-color:#020617;");

        Scene scene = new Scene(root,1400,800);

        stage.setTitle("Algorithm Visualizer");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args){
        launch();
    }
}