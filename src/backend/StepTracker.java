package backend;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StepTracker {

    public static class Step {

        public int[] array;
        public int i;
        public int j;
        public boolean swap;

        public Step(int[] array, int i, int j, boolean swap) {
            this.array = Arrays.copyOf(array, array.length);
            this.i = i;
            this.j = j;
            this.swap = swap;
        }
    }

    private List<Step> steps = new ArrayList<>();

    public void recordStep(int[] arr, int i, int j, boolean swap) {
        steps.add(new Step(arr, i, j, swap));
    }

    public List<Step> getSteps() {
        return steps;
    }
}