package com.codecurve.singletonclassdemo;

public class MainSingleton {

    /*
       ⭐ A Singleton is a design pattern that ensures:
          Only one object of a class is created.
          It provides a global access point to that object.

        Useful when:

        You want a single configuration manager
        Database connection pool
        Logger
        Caches
        Thread pools

       ⭐ Why Singleton Is Not easy in Java
        Creating “only one object” sounds simple, but Java class creation is affected by:

        Multi-threading
        Reflection
        Serialization
        Class loaders

       ⭐ A proper Singleton handles all of these issues.

          A singleton class must have:

          Requirement                 Meaning
          private constructor         Prevents direct creation using new
          static instance             Holds the single shared object
          public static getInstance() Returns the single object

    */



    public static void main(String[] args) {


        DataBaseConnectionSingletonBestPractice db1 = DataBaseConnectionSingletonBestPractice.getInstance();
        DataBaseConnectionSingletonBestPractice db2 = DataBaseConnectionSingletonBestPractice.getInstance();

        db1.connect();

        System.out.println(db1 == db2); // true → both are same object

    }
}
