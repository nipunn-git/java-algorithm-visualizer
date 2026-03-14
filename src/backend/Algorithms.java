package backend;

public class Algorithms {

    public static void bubbleSort(int[] arr, AlgorithmStats stats, StepTracker tracker){

        int n = arr.length;

        for(int i=0;i<n-1;i++){

            for(int j=0;j<n-i-1;j++){

                stats.incrementComparisons();

                tracker.recordStep(arr,j,j+1,false); // comparison

                if(arr[j] > arr[j+1]){

                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                    stats.incrementSwaps();

                    tracker.recordStep(arr,j,j+1,true); // swap
                }
            }
        }
    }

    public static void selectionSort(int[] arr, AlgorithmStats stats, StepTracker tracker){

        int n = arr.length;

        for(int i=0;i<n-1;i++){

            int min = i;

            for(int j=i+1;j<n;j++){

                stats.incrementComparisons();

                tracker.recordStep(arr,min,j,false);

                if(arr[j] < arr[min]){
                    min = j;
                }
            }

            if(min != i){

                int temp = arr[i];
                arr[i] = arr[min];
                arr[min] = temp;

                stats.incrementSwaps();

                tracker.recordStep(arr,i,min,true);
            }
        }
    }

    public static int linearSearch(int[] arr, int target, AlgorithmStats stats) {

        for (int i = 0; i < arr.length; i++) {

            stats.incrementComparisons();

            if (arr[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static int binarySearch(int[] arr, int target, AlgorithmStats stats) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            stats.incrementComparisons();

            if (arr[mid] == target)
                return mid;

            else if (arr[mid] < target)
                left = mid + 1;

            else
                right = mid - 1;
        }

        return -1;
    }
}