public class Account {
    private int balance = 1000;
    private final Object lock = new Object();

    public void withDraw(int amount) throws InterruptedException {

        synchronized (lock) {
            balance -= amount;

        }

    }

    public int getBalance() {
        return balance;
    }

}
