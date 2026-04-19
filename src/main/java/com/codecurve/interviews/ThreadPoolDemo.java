package com.codecurve.interviews;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ThreadPoolDemo {
    /*
    1. What is a Thread Pool?
    A Thread Pool is a collection of pre-created worker threads that repeatedly pick tasks from a queue and execute them,
    instead of creating a new thread for every task.

Interview One‑Liner 💡:

Thread pool improves performance by reusing threads, execute() is fire‑and‑forget, submit() returns Future,
and CompletableFuture enables non‑blocking asynchronous programming.

    2. Why Thread Pool Exists (Problem It Solves)
       Without Thread Pool

     -->For every request → create a new thread
       Problems:

     -->Thread creation is expensive
     -->Too many threads → CPU context switching
     -->High memory usage → OutOfMemoryError
     -->Application becomes slow or crashes



      With Thread Pool

      -->Fixed or controlled number of threads
      -->Threads are reused
      -->Tasks are queued and processed efficiently

      ✅ Better performance
      ✅ Controlled concurrency
      ✅ Predictable resource usage


Real-Time Use Case (Practical Scenario):

🛒 E‑Commerce Website (Very Common)
Scenario:

A user places an order → backend has to:

-->Save order in DB
-->Send confirmation email
-->Update inventory
-->Notify warehouse

❌ Bad Design (New Thread Per Task):

-->1000 users → 4000 threads → server crash
✅ Good Design (Thread Pool)

-->Thread pool of 50 threads
-->Tasks are queued
-->Stable & fast processing

✅ Order placement is fast
✅ Background tasks handled smoothly
✅ Server does not crash


When to Use Thread Pool (Interview Gold)
✅ Handling web requests
✅ Background jobs
✅ Parallel processing
✅ Asynchronous APIs
✅ Microservices I/O operations

✅ submit() can work with Runnable because ExecutorService treats every task as something
 whose completion can be tracked — even if it produces no result.

✅execute() just runs a task, while submit() runs a task and returns a Future to track result, exception, or cancellation.

     */


    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService service= Executors.newFixedThreadPool(3);

        for(int i=1;i<=6;i++){
            int taskId=i;

            Runnable task=()->{
                System.out.println("Task"+ taskId + "executed By"+Thread.currentThread().getName());
                try{
                    Thread.sleep(5000);
                }
                catch (InterruptedException ie){
                    Thread.currentThread().interrupt();
                }
            };

            Future<?> submit = service.submit(task);
            System.out.println(submit.get());
        }
   service.shutdown();

    }
}
