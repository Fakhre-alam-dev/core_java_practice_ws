package com.codecurve.interviews;

public class WayOfCreatingThreadingDemo {
    /*
     1. By Extending Thread Class
        Problem ❌
        -->Java allows only single inheritance
        -->You lose flexibility

     2. By Implementing Runnable Interface
        Why this is better?
        ✅ Better design
        ✅ Can extend other classes
        ✅ More flexible
        ✅ Recommended way

     3. By Implementing Callable interface
        -->When you:
        -->Want result/output
        -->Want exception handling
        -->Want thread pooling

     4. By Using Java 8 Feature
        -->Clean
        -->Simple
        -->Using Java 8
     */
    public static void main(String[] args) {
        /*
        ✅ Thread = Worker
        ✅ Runnable = Job without result
        ✅ Callable = Job with result
        ✅ Runnable is simpler
        ✅ Callable is advanced
        ✅ ExecutorService manages threads efficiently
         */

    }
}
