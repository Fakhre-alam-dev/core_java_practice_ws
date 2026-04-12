package com.codecurve.serializationpkg;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializationSample {

    /*
✅ What is Serialization?
   Serialization in Java is the process of converting an object into a byte stream so that it can be:

   Saved to a file
   Sent over a network
   Stored in a database
   Cached or passed between JVMs

   Once converted to bytes, the object can be easily reconstructed later.

📌 Key points:
   Java uses the java.io.Serializable marker interface.
   Only objects whose classes implement Serializable can be serialized.
   The state of the object (values of instance variables) is saved; methods are not.


   🔹 What cannot be serialized?

      Classes that do not implement Serializable
      Objects with fields marked as transient
      Fields that reference non‑serializable objects
      Static fields do not participate in serialization.

   🔹 Why static fields are not serialized?
      Serialization saves the state of an object.
      But static fields belong to the class, not to individual objects.

They are stored in Method Area / MetaSpace, not inside object memory.
So, when an object is serialized → only instance variables are written to the byte stream.
Static fields remain whatever value the JVM has for the class at runtime.
     */



    public static void main(String[] args) throws IOException {

        Vehicle polo=new Vehicle("volkswagen", "poloGT", 2021);
        ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream("polo.ser"));
        out.writeObject(polo);
        out.close();

        System.out.println("serialized data is saved in polo.ser");


    }
}
