package backend;

import java.util.Random;

public class RandomArrayGenerator {

    public static int[] generate(int size, int maxValue) {

        Random random = new Random();

        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(maxValue) + 1;
        }

        return arr;
    }
}