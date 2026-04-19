package com.codecurve.interviews;

public class FutureAndCompletableFutureDemo {

    /*
1️⃣ What is Future? (Short)

Future represents the result of an asynchronous task,
but the result can only be obtained in a blocking way.

Example:

ExecutorService executor = Executors.newSingleThreadExecutor();
Future<Integer> future = executor.submit(() -> {
    Thread.sleep(1000);
    return 10;
});

Integer result = future.get(); // BLOCKS
System.out.println(result);

Key Points (Future)

✅ Asynchronous execution
❌ get() blocks the thread
❌ No chaining
❌ No callbacks
❌ Poor exception handling

2️⃣ What is CompletableFuture? (Short)

CompletableFuture is an advanced Future that supports non‑blocking, callbacks,
chaining, and composition of async tasks.


CompletableFuture
    .supplyAsync(() -> 10)
    .thenAccept(result -> System.out.println(result));

Key Points (CompletableFuture)

✅ Non‑blocking
✅ Callbacks
✅ Chaining
✅ Combine multiple async tasks
✅ Better exception handling


3️⃣ Blocking vs Non‑Blocking (Most Important)
❌ Future (Blocking)
Integer result = future.get(); // thread waits

✅ CompletableFuture (Non‑Blocking)
cf.thenAccept(result -> System.out.println(result));

❌ Future – NOT possible
future.thenApply(...); // Compile error

✅ CompletableFuture – Possible

CompletableFuture
    .supplyAsync(() ->(x -> x * 2)    .supplyAsync(() -> 10)
    .thenAccept(System.out::println);


-->Future provides blocking access to async results, while CompletableFuture enables non‑blocking,
   chained, and composable asynchronous programming.


     */


    public static void main(String[] args) {

    }
}
