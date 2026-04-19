package com.codecurve.interviews;

class MyThread extends Thread{

    /*
    join() makes the current thread wait until another thread completes its execution

    sleep() pauses the current thread for a fixed time without releasing any lock.

    wait() causes the current thread
    to release the lock and wait until another thread calls notify() or notifyAll().

 Key Rules (Interview MUST)
✅ Must be called inside synchronized block
✅ Releases object lock
✅ Waits indefinitely (or timed)

notify() → wakes one arbitrary waiting thread
notifyAll() → wakes all waiting threads


✅ wait() vs join():

Feature         wait()                   join()
Purpose         Thread communication     Thread coordinationLock
released        ✅ Yes                   ❌ No
Used with       synchronized             Thread object
Wakes up by     notify                   Thread completion


✅ join() vs sleep()

Feature               join()                 sleep()
Depends on            Another thread         Time
Lock released         ❌ No                  ❌ No
Usage                 Wait for thread        Pause execution
     */

    public MyThread(String threadName){
        super(threadName);
    }

    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName()+" "+ "running successfully");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}

public class ThreadMethodDemo {

    public static void main(String[] args) throws InterruptedException {
        MyThread t1=new MyThread("Thread-0");
        MyThread t2=new MyThread("Thread-1");
        MyThread t3=new MyThread("Thread-2");
        t1.start();
        t1.join();
        t2.start();
        t2.join();
        t3.start();
        t3.join();

    }
}
