package backend;

public class AlgorithmStats {

    private int comparisons;
    private int swaps;
    private String algorithmName;

    public AlgorithmStats(String algorithmName) {
        this.algorithmName = algorithmName;
        this.comparisons = 0;
        this.swaps = 0;
    }

    public void incrementComparisons() {
        comparisons++;
    }

    public void incrementSwaps() {
        swaps++;
    }

    public int getComparisons() {
        return comparisons;
    }

    public int getSwaps() {
        return swaps;
    }

    public String getAlgorithmName() {
        return algorithmName;
    }
}