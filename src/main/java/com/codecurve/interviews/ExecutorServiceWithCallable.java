package com.codecurve.interviews;

import java.util.concurrent.*;

public class ExecutorServiceWithCallable implements Callable<Integer> {

    /*
    ExecutorService is a high‑level concurrency framework that manages thread creation,
    scheduling, and execution of tasks efficiently.

    execute()           Run task, no result
    submit()            Run task, get result
    shutdown()          Finish existing work,stop
    shutdownNow()       Stop immediately
    awaitTermination()  Wait for completion



    Executors.newSingleThreadExecutor();---->One Thread , ✅ Tasks run one by one
    Executors.newFixedThreadPool(5);-->Fixed Number of Thread, most commonly used
    Executors.newCachedThreadPool();--> Cache Thread Pool


    ✅ Thread reuse
    ✅ Better performance
    ✅ Controlled concurrency
    ✅ Cleaner code
    ✅ Industry standard

     */

    @Override
    public Integer call() throws Exception {
        return 2000;
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService service= Executors.newFixedThreadPool(3);
        for(int i=1;i<=10;i++) {
            Future<Integer> result = service.submit(new ExecutorServiceWithCallable());
            System.out.println(Thread.currentThread().getName()+":"+result.get());
        }
        service.shutdown();

        /*
        Layman Explanation:

        -->Task goes to executor
        -->Executor gives it to a thread
        -->Result stored in Future
        -->get() waits and returns result

         */

    }


}
