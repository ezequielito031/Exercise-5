public class BankTask implements Runnable {
    private final BankAccount account;
    private final int amount;
    private final boolean useSafeMethod;

    public BankTask(BankAccount account, int amount, boolean useSafeMethod) {
        this.account = account;
        this.amount = amount;
        this.useSafeMethod = useSafeMethod;
    }

    @Override
    public void run() {
        if (useSafeMethod) {
            account.withdrawSafe(amount);
        } else {
            account.withdrawUnsafe(amount);
        }
    }
}