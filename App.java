public class App {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("========== Exercise 1: Greeting Threads ==========");
        exercise1();

        System.out.println("\n========== Exercise 2: Thread States ==========");
        exercise2();

        System.out.println("\n========== Exercise 3: Bank Account Race Condition (UNSAFE) ==========");
        exercise3Unsafe();

        System.out.println("\n========== Exercise 3: Bank Account Race Condition (SAFE - synchronized) ==========");
        exercise3Safe();

        System.out.println("\n========== Exercise 4: Coordination with join() ==========");
        exercise4();
    }

    // Exercise 1
    public static void exercise1() throws InterruptedException {
        GreeterTask greeter = new GreeterTask();

        Thread t1 = new Thread(greeter, "Lehman-Thread-1");
        Thread t2 = new Thread(greeter, "Lehman-Thread-2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }

    // Exercise 2
    public static void exercise2() {
        ThreadStateDemo.runDemo();
    }

    // Exercise 3 (unsafe)
    public static void exercise3Unsafe() throws InterruptedException {
        BankAccount account = new BankAccount();

        Thread husband = new Thread(new BankTask(account, 700, false), "Husband");
        Thread wife = new Thread(new BankTask(account, 700, false), "Wife");

        husband.start();
        wife.start();

        husband.join();
        wife.join();

        System.out.println("Final balance (unsafe): $" + account.getBalance());
    }

    // Exercise 3 (safe synchronized)
    public static void exercise3Safe() throws InterruptedException {
        BankAccount account = new BankAccount();

        Thread husband = new Thread(new BankTask(account, 700, true), "Husband");
        Thread wife = new Thread(new BankTask(account, 700, true), "Wife");

        husband.start();
        wife.start();

        husband.join();
        wife.join();

        System.out.println("Final balance (safe): $" + account.getBalance());
    }

    // Exercise 4
    public static void exercise4() throws InterruptedException {
        HeavyCalculationTask task = new HeavyCalculationTask();
        Thread calcThread = new Thread(task, "Calc-Thread");

        calcThread.start();

        // Wait for calculation to finish
        calcThread.join();

        System.out.println("Calculation Finished: " + task.getResult());
    }
}