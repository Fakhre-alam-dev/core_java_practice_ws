package com.codecurve.interviews;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceDemoWithRunnable implements Runnable{

    /*
    1. Why ExecutorService exists:
    Old way of creating Thread


    Thread t1 = new Thread(task);
    t1.start();

    Thread t2 = new Thread(task);
    t2.start();

    What is wrong here? ❌

    -->You create new thread every time
    -->Threads are heavy and costly
    No control over:

    -->How many threads run
    -->When they stop
    -->Resource usage
App may crash if too many threads are created

What is ExecutorService? (Simple definition)
-->ExecutorService is a framework that manages a pool of threads and executes tasks for us.

In very simple words:
✅ You give task
✅ ExecutorService decides:

-->Which thread will run it
-->When it will run
-->How many threads to use

✅ You don’t manage threads manually



     */

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + "are running");

    }

    public static void main(String[] args) {
        /*
        What is happening?

        newFixedThreadPool(3) → only 3 threads
        10 tasks submitted
        Tasks are queued
        Threads are reused
        No thread explosion ✅
         */
        ExecutorService service= Executors.newFixedThreadPool(3);
        for(int i=1;i<=10;i++){
            service.execute(new ExecutorServiceDemoWithRunnable());
        }
        service.shutdown();

    }


}
