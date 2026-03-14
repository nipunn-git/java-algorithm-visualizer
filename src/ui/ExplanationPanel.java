package ui;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class ExplanationPanel extends VBox {

    private Label text;

    public ExplanationPanel(){

        setPadding(new Insets(15));
        setSpacing(10);

        setStyle("""
                -fx-background-color:#0f172a;
                -fx-background-radius:12;
                """);

        Label title = new Label("Algorithm Step");

        title.setStyle("""
                -fx-text-fill:#38bdf8;
                -fx-font-size:16px;
                -fx-font-weight:bold;
                """);

        text = new Label("");

        text.setStyle("""
                -fx-text-fill:#e2e8f0;
                -fx-font-size:13px;
                """);

        text.setWrapText(true);

        getChildren().addAll(title,text);
    }

    public void updateText(String newText){
        text.setText(newText);
    }

    public void showDefinition(String algorithm){

        String definition="";

        switch(algorithm){

            case "Bubble Sort":
                definition=
                        "Bubble Sort\n\n"+
                                "Repeatedly compares adjacent elements\n"+
                                "and swaps them if they are in wrong order.\n\n"+
                                "Time Complexity: O(n²)";
                break;

            case "Selection Sort":
                definition=
                        "Selection Sort\n\n"+
                                "Finds the minimum element\n"+
                                "and places it at correct position.\n\n"+
                                "Time Complexity: O(n²)";
                break;

            case "Linear Search":
                definition=
                        "Linear Search\n\n"+
                                "Checks every element one by one\n"+
                                "until target is found.\n\n"+
                                "Time Complexity: O(n)";
                break;

            case "Binary Search":
                definition=
                        "Binary Search\n\n"+
                                "Works on sorted array.\n"+
                                "Divides array into halves repeatedly.\n\n"+
                                "Time Complexity: O(log n)";
                break;
        }

        text.setText(definition);
    }
}