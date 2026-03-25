package com.codecurve.singletonclassdemo;

public class DataBaseConnectionSingletonLazyLoading {

    //make constructor private will prevent object creation from outside the class
    private DataBaseConnectionSingletonLazyLoading() {
    }

    /*
       LAZY INITIALIZATION (Non-Thread‑Safe)
       When to use?

       When instance creation is expensive
       BUT NOT for multithreaded apps

       In Multithreaded environment class will not work as singleton

       private static DataBaseConnectionSingletonLazyLoading instance;

       public static DataBaseConnectionSingletonLazyLoading getInstance() {
        if (instance == null) {
            instance = new DataBaseConnectionSingletonLazyLoading(); // ❌ Not thread-safe
        }
        return instance;
    }
     */



    /*
    To make THREAD‑SAFE LAZY INITIALIZATION using synchronized, it will work in multithreaded environment

    ✔️ Pros
       Thread-safe

    ❌ Cons
       Slow due to synchronized on every call


       ❗ Problem With This Approach
          After the instance is created, the synchronized still locks the entire method for every call.
          Result:
          Slow performance under heavy load
          Many threads waiting even though they don’t need to

    private static DataBaseConnectionSingletonLazyLoading instance;
    public static synchronized DataBaseConnectionSingletonLazyLoading getInstance() {
        if (instance == null) {
            instance = new DataBaseConnectionSingletonLazyLoading();
        }
        return instance;
    }
     */



    /*
        DOUBLE-CHECK LOCKING (Best lazy until Java 5)
        Most popular thread-safe lazy singleton
        Its recommended approach

        ✔️ Pros
           High performance
           Thread-safe
           Lazy loading


          🧠 Step 1: First if (instance == null) — Quick Check
             This check happens without locking.
           ➡ ️ Most of the time, the instance is already created, so threads skip everything and return it immediately.

             Step 2: synchronized block — Lock only when needed
             Only when the instance is missing do threads enter the synchronized block.
          ➡️ Fewer threads wait.
          ➡️ Locking happens only during first‑time creation.

          🔍 Step 3: Second if (instance == null) — Double Check
             Once inside the synchronized block, we check again.
             Why check twice?
             Because multiple threads may reach the first if simultaneously.
             Without the second check, they could create multiple objects.

          ⭐ Why volatile is required?
             In multi‑threading, instruction reordering can cause threads to see half‑constructed objects.


          Example of danger:
          Thread A starts creating object
          → Memory is allocated
          → Reference is assigned to instance
          → But constructor is not fully finished

          Thread B sees a non-null instance
          → Tries to use it
          → Crash / weird behavior
          volatile prevents this.

     */

    private static volatile DataBaseConnectionSingletonLazyLoading instance;
    public static DataBaseConnectionSingletonLazyLoading getInstance() {
        if (instance == null) {                 // 1st check
            synchronized (DataBaseConnectionSingletonLazyLoading.class) {
                if (instance == null) {         // 2nd check
                    instance = new DataBaseConnectionSingletonLazyLoading();
                }
            }
        }
        return instance;
    }


}