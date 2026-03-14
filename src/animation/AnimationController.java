package animation;

import backend.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Alert;
import javafx.scene.control.TextInputDialog;
import javafx.util.Duration;
import ui.ArrayCanvas;
import ui.StatsPanel;
import ui.ExplanationPanel;
import ui.PseudoCodePanel;
import ui.ComplexityGraphPanel;

import java.util.Arrays;
import java.util.Optional;

public class AnimationController {

    private ArrayCanvas canvas;
    private StatsPanel statsPanel;
    private ExplanationPanel explanationPanel;
    private PseudoCodePanel pseudoPanel;
    private ComplexityGraphPanel graphPanel;

    private Timeline timeline;

    private int[] currentArray;

    private double speed = 800;

    public AnimationController(
            ArrayCanvas canvas,
            StatsPanel statsPanel,
            ExplanationPanel explanationPanel,
            PseudoCodePanel pseudoPanel,
            ComplexityGraphPanel graphPanel){

        this.canvas = canvas;
        this.statsPanel = statsPanel;
        this.explanationPanel = explanationPanel;
        this.pseudoPanel = pseudoPanel;
        this.graphPanel = graphPanel;
    }

    public void setSpeed(double value){

        speed = 1000 - value;

        if(speed < 200) speed = 200;

        if(timeline != null){
            timeline.setRate(1000.0 / speed);
        }
    }

    public void generateRandom(){

        currentArray = RandomArrayGenerator.generate(10,100);

        StringBuilder numbers = new StringBuilder();

        for(int n : currentArray)
            numbers.append(n).append(", ");

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Random Array Generated");
        alert.setHeaderText("Generated Numbers");
        alert.setContentText(numbers.toString());

        alert.showAndWait();

        canvas.drawArray(currentArray,-1,-1,false,false);

        explanationPanel.updateText(
                "Random Array Generated\n\n"+
                        numbers+
                        "\n\nChoose algorithm and press PLAY."
        );
    }

    public void startVisualization(String input,String algorithm){

        pseudoPanel.setAlgorithm(algorithm);
        explanationPanel.showDefinition(algorithm);
        graphPanel.updateGraph(algorithm);

        int[] arr;

        if(input != null && !input.isEmpty()){

            String[] parts = input.split(",");

            arr = new int[parts.length];

            for(int i=0;i<parts.length;i++)
                arr[i] = Integer.parseInt(parts[i].trim());
        }
        else{
            arr = currentArray;
        }

        if(arr == null) return;

        currentArray = arr;

        statsPanel.updateStats(0,0,"-");
        statsPanel.updateSteps(0);

        if(timeline != null){
            timeline.stop();
        }

        if(algorithm.equals("Binary Search")){
            runBinarySearch(arr);
            return;
        }

        if(algorithm.equals("Linear Search")){
            runLinearSearch(arr);
            return;
        }

        runSorting(arr,algorithm);
    }

    private void runBinarySearch(int[] arr){

        Arrays.sort(arr);

        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("Enter number to search");

        Optional<String> result = dialog.showAndWait();

        if(result.isEmpty()) return;

        int target = Integer.parseInt(result.get());

        statsPanel.updateStats(0,0,"O(log n)");

        int left = 0;
        int right = arr.length - 1;

        timeline = new Timeline();

        int step = 0;
        int comparisons = 0;
        final int comp=comparisons;
        while(left <= right){

            int mid = (left + right)/2;

            int l = left;
            int r = right;
            int m = mid;
            int s = step;

            KeyFrame frame = new KeyFrame(
                    Duration.millis(step * speed),
                    e -> {

                        canvas.drawArray(arr,m,-1,false,false);
                        canvas.drawBinaryPointers(l,m,r,arr.length);

                        pseudoPanel.highlight(3);

                        explanationPanel.updateText(
                                "Binary Search Step "+s+
                                        "\nLeft="+l+
                                        "\nRight="+r+
                                        "\nMid="+m+
                                        "\nValue="+arr[m]
                        );

                        statsPanel.updateSteps(s);
                        statsPanel.updateStats(0,comp,"O(log n)");

                        if(arr[m] == target){

                            canvas.drawArray(arr,m,-1,false,true);

                            explanationPanel.updateText(
                                    "Element FOUND!\nIndex = "+m
                            );

                            timeline.pause();
                        }
                    });

            timeline.getKeyFrames().add(frame);

            comparisons++;

            if(arr[mid] == target)
                break;

            if(arr[mid] < target)
                left = mid + 1;
            else
                right = mid - 1;

            step++;
        }

        timeline.play();
    }

    private void runLinearSearch(int[] arr){

        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("Enter number to search");

        Optional<String> result = dialog.showAndWait();

        if(result.isEmpty()) return;

        int target = Integer.parseInt(result.get());

        statsPanel.updateStats(0,0,"O(n)");

        timeline = new Timeline();

        int comparisons = 0;
        final int comp = comparisons;
        for(int i=0;i<arr.length;i++){

            int index = i;

            KeyFrame frame = new KeyFrame(
                    Duration.millis(i * speed),
                    e -> {

                        canvas.drawArray(arr,index,-1,false,false);

                        pseudoPanel.highlight(1);

                        explanationPanel.updateText(
                                "Checking index "+index+
                                        "\nValue="+arr[index]+
                                        "\nTarget="+target
                        );

                        statsPanel.updateSteps(index);
                        statsPanel.updateStats(0,comp,"O(n)");

                        if(arr[index] == target){

                            canvas.drawArray(arr,index,-1,false,true);

                            explanationPanel.updateText(
                                    "Element FOUND\nIndex="+index
                            );

                            timeline.pause();
                        }
                    });

            timeline.getKeyFrames().add(frame);

            comparisons++;
        }

        timeline.play();
    }

    private void runSorting(int[] arr,String algorithm){

        AlgorithmStats stats = new AlgorithmStats(algorithm);
        StepTracker tracker = new StepTracker();

        if(algorithm.equals("Bubble Sort"))
            Algorithms.bubbleSort(arr,stats,tracker);

        if(algorithm.equals("Selection Sort"))
            Algorithms.selectionSort(arr,stats,tracker);

        var steps = tracker.getSteps();

        timeline = new Timeline();

        for(int i=0;i<steps.size();i++){

            var step = steps.get(i);
            int stepNumber = i;

            KeyFrame frame = new KeyFrame(
                    Duration.millis(i * speed),
                    e -> {

                        canvas.drawArray(
                                step.array,
                                step.i,
                                step.j,
                                step.swap,
                                false
                        );

                        pseudoPanel.highlight(2);

                        explanationPanel.updateText(
                                "Sorting Step "+stepNumber+
                                        "\nComparing index "+step.i+
                                        " and "+step.j
                        );

                        statsPanel.updateSteps(stepNumber);

                        statsPanel.updateStats(
                                stats.getSwaps(),
                                stats.getComparisons(),
                                "O(n²)"
                        );
                    });

            timeline.getKeyFrames().add(frame);
        }

        timeline.play();
    }

    public void pause(){

        if(timeline != null){

            if(timeline.getStatus() == Timeline.Status.RUNNING)
                timeline.pause();
            else
                timeline.play();
        }
    }
}