package ui;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class PseudoCodePanel extends VBox {

    private Label[] lines = new Label[10];

    public PseudoCodePanel(){

        setPadding(new Insets(20));
        setSpacing(8);

        setStyle("-fx-background-color:#0f172a; -fx-background-radius:20;");

        Label title = new Label("Pseudo Code");

        title.setFont(Font.font(18));
        title.setTextFill(Color.web("#38bdf8"));

        getChildren().add(title);

        for(int i=0;i<lines.length;i++){

            lines[i] = new Label("");

            lines[i].setTextFill(Color.WHITE);
            lines[i].setFont(Font.font(13));

            getChildren().add(lines[i]);
        }
    }

    public void setAlgorithm(String algorithm){

        clear();

        if(algorithm.equals("Bubble Sort")){

            set(
                    "for i = 0 to n-1",
                    "  for j = 0 to n-i-1",
                    "    if arr[j] > arr[j+1]",
                    "       swap(arr[j],arr[j+1])"
            );
        }

        else if(algorithm.equals("Selection Sort")){

            set(
                    "for i = 0 to n-1",
                    "   min = i",
                    "   for j = i+1 to n",
                    "       if arr[j] < arr[min]",
                    "            min = j",
                    "   swap(arr[i],arr[min])"
            );
        }

        else if(algorithm.equals("Linear Search")){

            set(
                    "for i = 0 to n",
                    "   if arr[i] == target",
                    "       return index",
                    "return not found"
            );
        }

        else if(algorithm.equals("Binary Search")){

            set(
                    "left = 0",
                    "right = n - 1",
                    "while(left <= right)",
                    "   mid = (left+right)/2",
                    "   compare arr[mid]",
                    "   update search range"
            );
        }
    }

    private void clear(){

        for(Label l : lines){
            l.setText("");
        }
    }

    private void set(String... code){

        for(int i=0;i<code.length;i++){
            lines[i].setText(code[i]);
        }
    }

    public void highlight(int index){

        for(int i=0;i<lines.length;i++){

            if(lines[i].getText().isEmpty()) continue;

            if(i == index)
                lines[i].setTextFill(Color.web("#22c55e"));
            else
                lines[i].setTextFill(Color.WHITE);
        }
    }
}