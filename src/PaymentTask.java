public class PaymentTask implements Runnable {
    private final Account account;

    public PaymentTask(Account account) {
        this.account = account;
    }


    @Override
    public void run() {
        try {
            account.withDraw(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
