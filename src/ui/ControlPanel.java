package ui;

import animation.AnimationController;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;

public class ControlPanel extends HBox {

    public ControlPanel(AnimationController controller){

        setSpacing(10);
        setPadding(new Insets(10));

        setStyle("-fx-background-color:#1e293b;");

        TextField input = new TextField();
        input.setPromptText("Enter array e.g. 5,3,8,1");

        ComboBox<String> algorithm1 = new ComboBox<>();

        algorithm1.getItems().addAll(
                "Bubble Sort",
                "Selection Sort",
                "Linear Search",
                "Binary Search"
        );

        algorithm1.setValue("Bubble Sort");



        Button random = new Button("Random");
        random.setOnAction(e -> controller.generateRandom());

        Button play = new Button("Play");

        play.setOnAction(e ->
                controller.startVisualization(
                        input.getText(),
                        algorithm1.getValue()
                )
        );

        Button pause = new Button("Pause");
        pause.setOnAction(e -> controller.pause());

        Slider speed = new Slider(0,1000,500);

        speed.valueProperty().addListener(
                (obs,oldVal,newVal) ->
                        controller.setSpeed(newVal.doubleValue())
        );

        Label speedLabel = new Label("Speed");
        speedLabel.setStyle("-fx-text-fill:#ffffff; -fx-font-weight:bold;");

        getChildren().addAll(
                input,
                algorithm1,

                random,
                play,
                pause,
                speedLabel,
                speed
        );
    }
}