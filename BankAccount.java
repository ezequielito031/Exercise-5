public class BankAccount {
    private int balance = 1000;

    public int getBalance() {
        return balance;
    }

    // UNSAFE version (for race condition demo)
    public void withdrawUnsafe(int amount) {
        String name = Thread.currentThread().getName();

        System.out.println(name + " trying to withdraw $" + amount + " | Current balance: $" + balance);

        if (balance >= amount) {
            // Artificial delay to make race condition more likely
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            balance -= amount;
            System.out.println(name + " completed withdrawal. New balance: $" + balance);
        } else {
            System.out.println(name + " denied. Insufficient funds. Balance: $" + balance);
        }
    }

    // SAFE version (fix with synchronized)
    public synchronized void withdrawSafe(int amount) {
        String name = Thread.currentThread().getName();

        System.out.println(name + " trying to withdraw $" + amount + " | Current balance: $" + balance);

        if (balance >= amount) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            balance -= amount;
            System.out.println(name + " completed withdrawal. New balance: $" + balance);
        } else {
            System.out.println(name + " denied. Insufficient funds. Balance: $" + balance);
        }
    }
}