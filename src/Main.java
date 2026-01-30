class Main {
    public static void main(String[] args) throws InterruptedException {
        Account account = new Account();

        Thread t1 = new Thread(new PaymentTask(account));
        Thread t2 = new Thread(new PaymentTask(account));
        Thread t3 = new Thread(new PaymentTask(account));

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();


        System.out.println("Final balance " + account.getBalance());

    }
}