package com.codecurve.serializationpkg;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DeserializedSample {

    /*
    ✅ What is Deserialization?
       Deserialization is the reverse process—reading the byte stream and restoring it back into a fully functional Java object.
       It recreates the object with the exact state it had during serialization.
     */



    public static void main(String[] args) {
        Vehicle polo=null;
        try{
            ObjectInputStream in=new ObjectInputStream(new FileInputStream("polo.ser"));
            polo=(Vehicle) in.readObject();
            in.close();

        }
        catch (Exception ex){
            ex.printStackTrace();
        }
        System.out.println(polo);
    }
}
