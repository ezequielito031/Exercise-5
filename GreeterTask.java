public class GreeterTask implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Hello from " + Thread.currentThread().getName() + " (" + i + ")");
            try {
                Thread.sleep(500); // 500ms
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " interrupted.");
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}