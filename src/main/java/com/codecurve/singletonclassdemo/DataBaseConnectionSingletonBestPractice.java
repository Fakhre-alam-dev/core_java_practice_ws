package com.codecurve.singletonclassdemo;

public class DataBaseConnectionSingletonBestPractice {


    /*
      Best Singleton Example (Bill Pugh Singleton)
      Bill Pugh (full name: William Worthington “Bill” Pugh Jr.)
      is a well‑known American computer scientist

      The Bill Pugh Singleton approach is fully applicable after Java 5,
      and in fact it became even more reliable because of the revised Java Memory Model introduced in Java 5.


      ✅ Why It Works After Java 5
         The Bill Pugh approach relies on Java’s class-loading mechanism, not on volatile or synchronization.
         Java class loading guarantees:

         A class is loaded and initialized only once by one thread.
         The static inner class is initialized lazily—only when accessed.
         Initialization of static fields is thread-safe by definition.

         These guarantees became formally specified and strengthened in the new Java Memory Model introduced in Java 5,
         Making the pattern completely safe and widely recommended.


      ✅ Why It’s Preferred Over Double‑Checked Locking Post‑Java 5
         Although double‑checked locking (with volatile) became safe after Java 5, the Bill Pugh approach is:

         Simpler (no volatile, no double checks)
         Faster (no runtime locking at all)
         Cleaner (no complex concurrency code)
         100% guaranteed by JVM class initialization rules

         Most Java experts recommend Bill Pugh’s pattern unless you need Enum Singleton.


         🔥 Bill Pugh Singleton vs Double‑Checked Locking (DCL)
            Since the user only asked for a comparison, this answer is concise, clear, and to the point.

       ✅ 1. Conceptual Explanation
          🔹 Bill Pugh Singleton
             Uses a static inner helper class.
             The Singleton instance is created only when the inner class is loaded.
             Key idea:
             JVM guarantees that class loading is thread‑safe, so no need for synchronized or volatile.

          🔹 Double‑Checked Locking (DCL)
             Uses lazy initialization + synchronization, but only when creating the instance.
             Key idea:
             Check null → lock → check again → create instance.
             Requires volatile to avoid instruction reordering.

     */


    // 1. Private constructor — prevents creating objects from outside
    private DataBaseConnectionSingletonBestPractice() {
        System.out.println("Singleton Object Created");
    }

    // 2. Static inner class — holds the Singleton instance
    private static class Holder {
        private static final DataBaseConnectionSingletonBestPractice INSTANCE = new DataBaseConnectionSingletonBestPractice();
    }

    // 3. Global access method — returns the same instance every time
    public static DataBaseConnectionSingletonBestPractice getInstance() {
        return Holder.INSTANCE;
    }

    // Example method
    public void connect() {
        System.out.println("Connected to database!");
    }
}

