package com.codecurve.interviews;



class BankAccount {

    /*

void withdraw(int amount) {
    synchronized (this) {
        if (balance >= amount) {
            balance = balance - amount;
        }
    }


     */


    int balance = 10000;

  synchronized void withdraw(int amount) {
        System.out.println(Thread.currentThread().getName() +
                " checking balance: " + balance);

        if (balance >= amount) {
            balance = balance - amount;
            System.out.println(Thread.currentThread().getName() +
                    " withdrew " + amount +
                    ", remaining balance: " + balance);
        } else {
            System.out.println("Insufficient balance");
        }
    }
}


class WithdrawTask implements Runnable {
    BankAccount account;

    WithdrawTask(BankAccount account) {
        this.account = account;
    }

    public void run() {
        account.withdraw(8000);
    }
}




public class SynchronizedDemo_1 {
    /*
    volatile ensures visibility but not atomicity,
    whereas synchronized ensures visibility, atomicity, and mutual exclusion by using locks.

    volatile:
    Ensures visibility of changes to variables across threads.
     */

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        Thread t1 = new Thread(new WithdrawTask(account), "Thread-1");
        Thread t2 = new Thread(new WithdrawTask(account), "Thread-2");

        t1.start();
        t2.start();

    }
}
