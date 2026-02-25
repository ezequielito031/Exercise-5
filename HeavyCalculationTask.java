public class HeavyCalculationTask implements Runnable {
    private long result = 0;

    @Override
    public void run() {
        // "Heavy Calculation" (reduced from 1 billion if your PC is slow)
        for (int i = 1; i <= 100_000_000; i++) {
            result += i;
        }
    }

    public long getResult() {
        return result;
    }
}