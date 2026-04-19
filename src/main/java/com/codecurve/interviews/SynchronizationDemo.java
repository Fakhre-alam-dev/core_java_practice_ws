package com.codecurve.interviews;

class TicketBooking implements Runnable{
    int seats=1;

    void bookSeat(){
        if(seats>0){

            System.out.println("Seat booked by " + Thread.currentThread().getName());
            seats--;
        } else {
            System.out.println("No seats available");
        }

    }

    @Override
    public void run() {
        bookSeat();

    }
}



public class SynchronizationDemo {
    /*
✅ Technical Definition:
Synchronization is a mechanism that controls access to shared resources in a
multithreaded environment so that only one thread can execute a critical section at a time.

✅ Why Synchronization is Needed?
Because of 3 big problems in multithreading:
1️⃣ Race Condition
Two or more threads compete to update the same data.
2️⃣ Data Inconsistency
Final result depends on execution order.
3️⃣ Unpredictable Output
Sometimes correct, sometimes wrong.


✅ Real‑Time Programming Example (Bank Account)
❌ Without Synchronization (Problem)


class BankAccount {
    int balance = 10000;

    void withdraw(int amount) {
        balance = balance - amount;
    }
}

Two threads:

Thread A withdraws 8000
Thread B withdraws 8000

❌ Final balance may become 2000 or even -6000


✅ With Synchronization (Correct)

class BankAccount {
    int balance = 10000;

    synchronized void withdraw(int amount) {
        balance = balance - amount;
       }

✅ Only one thread enters withdraw() at a time
✅ Other threads wait
✅ Data remains consistent

✅ How Synchronization Works Internally (Simple)

Every Java object has a lock (monitor)
synchronized keyword uses this lock
Thread must acquire the lock before entering
Other threads are blocked
Lock is released after execution

✅ Types of Synchronization (Interview MUST)
1️⃣ Method Synchronization

synchronized void withdraw() {
    // critical section
}
Locks entire method
Simple but slower

2️⃣ Block Synchronization (Recommended)

void withdraw() {
    synchronized(this) {
        balance = balance - amount;
    }
}
✅ Better performance
✅ Only critical code is locked


✅ Real‑Time Use Case (Industry)
Web Application (Spring / Backend)

Multiple users hit API at same time
Shared resource:

Inventory count
Seat booking
Wallet balance

Without synchronization:

Overbooking
Negative balance
Data corruption

With synchronization:
✅ Safe transactions
✅ Correct data

✅ Advantages of Synchronization:

✅ Prevents data corruption
✅ Ensures consistency
✅ Thread safety

❌ Disadvantages (Interview Point):

❌ Slower performance
❌ Threads have to wait
❌ Can cause deadlock if misused
👉 Use only where needed

✅ One‑Line Interview Answer ✅

Synchronization ensures that only one thread accesses a shared resource at a time,
preventing race conditions and data inconsistency.

     */

    public static void main(String[] args) {
        Thread t1=new Thread(new TicketBooking());
        t1.start();

        Thread t2=new Thread(new TicketBooking());
        t2.start();

        Thread t3=new Thread(new TicketBooking());
        t3.start();

        Thread t4=new Thread(new TicketBooking());
        t4.start();

    }
}
