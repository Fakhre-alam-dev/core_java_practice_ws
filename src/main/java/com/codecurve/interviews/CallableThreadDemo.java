package com.codecurve.interviews;

import java.util.concurrent.*;

public class CallableThreadDemo implements Callable<Integer> {
    /*
  Callable is a task that a thread runs AND returns a result.
  Key ideas:
  ✅ Returns a value
  ✅ Can throw exceptions
  ✅ More powerful than Runnable

  But Callable cannot be started directly.
  It needs ExecutorService.



   Runnable vs Callable (Very clear comparison)

   Feature               Runnable               Callable
   Returns value         ❌No                      ✅Yes
   Method name           run()                     call()
   Exception handling    ❌No checked exception    ✅ Yes
   Used when             Fire‑and‑forget            Need result
   Available since       Java 1.0                  Java 5
 */

    @Override
    public Integer call() throws Exception {
        return 10;
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService service= Executors.newSingleThreadExecutor();
        Future<Integer> result = service.submit(new CallableThreadDemo());
        System.out.println(result.get());
        service.shutdown();

    }

}
