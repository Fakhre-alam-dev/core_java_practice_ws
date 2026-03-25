package com.codecurve.singletonclassdemo;

public class DataBaseConnectionSingletonEagerLoading {

    /*
    EAGER INITIALIZATION (Simplest & Thread‑Safe)
🔍  When to use?

    When object is lightweight
    When you always need the instance


    ✔️ Pros

       Simple
       Thread-safe (class loading is thread-safe)

    ❌ Cons

       Instance is created even if unused

     */

    //instance will create at the time of class loading only once
    private static final DataBaseConnectionSingletonEagerLoading instance =
            new DataBaseConnectionSingletonEagerLoading();

    //make constructor private will prevent object creation from outside the class
    private DataBaseConnectionSingletonEagerLoading(){

    }

    //will get object by calling getInstance method
    public static DataBaseConnectionSingletonEagerLoading getInstance() {
        return instance;
    }




}
