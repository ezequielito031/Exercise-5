public class ThreadStateDemo {

    public static void runDemo() {
        Thread sleeper = new Thread(() -> {
            try {
                Thread.sleep(2000); // sleep for 2 seconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "State-Sleeper");

        // State after creation
        System.out.println("State after creation: " + sleeper.getState()); // NEW

        sleeper.start();

        // State right after start
        System.out.println("State right after start: " + sleeper.getState());

        try {
            Thread.sleep(500); // give child thread time to enter sleep
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // While sleeping
        System.out.println("State while sleeping: " + sleeper.getState()); // TIMED_WAITING

        try {
            sleeper.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // After finish
        System.out.println("State after finish: " + sleeper.getState()); // TERMINATED
    }
}