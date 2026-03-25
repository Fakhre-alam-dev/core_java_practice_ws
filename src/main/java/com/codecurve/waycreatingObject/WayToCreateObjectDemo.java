package com.codecurve.waycreatingObject;

import java.io.*;
import java.lang.reflect.InvocationTargetException;

public class WayToCreateObjectDemo {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, IOException {

         /*
           How many way to create object in java
           1. Using new keyword:                       Normal Object Creation
           2. Using Reflection (Class.forName):        JDBC drivers, dynamic loading
           3. Using clone() Method:                    Prototype design pattern
           4. Using Deserialization:                   Restoring session / cached objects
           5. Using Factory Method / Builder Pattern:  Builders, singletons, logger, JDBC
         */


        //1. Using new keyword:
        System.out.println("Using New Keyword------------");
        Employee employee=new Employee("akber", "delhi");
        System.out.println(employee);

        //2.Using Reflection (Class.forName() / getDeclaredConstructor().newInstance())
        //Reflection allows Java to create objects at runtime without knowing the class name at compile time.
        // Used in frameworks like Spring, Hibernate, etc.

        System.out.println("Using Reflection--------------");
        Class<?> cls = Class.forName("com.codecurve.waycreatingObject.Employee");
        Employee employee1 = (Employee) cls.getDeclaredConstructor().newInstance();
        employee1.setName("John");
        employee1.setAddress("USA");
        System.out.println(employee1.toString());
        System.out.println(employee==employee1);

        //3. Using clone() method, Scenario: copy of an existing object in memory.
        //Creates a copy of an existing object.The class must implement Cloneable,
        // and clone() uses Object class's cloning mechanism.
        System.out.println("Using Clone---------------");
        Employee emp1 = new Employee("Sriman","Hyd");
        Employee emp2=emp1.clone();
        System.out.println(emp2);
        System.out.println(emp2==emp1);

        //4. Using Factory Method (getInstance() or valueOf()),
        // or custom static methods to control object creation. Example: Integer.valueOf(10)
        // Controlling object creation (like Singleton or caching).

        Employee emp3=Employee.getInstance();
        emp3.setName("ehtasham");
        emp3.setAddress("kolkata");

        System.out.println(emp3);

        Integer num = Integer.valueOf(10);
        System.out.println("Built in Factory method to create object:"+num);



        //5. Using Deserialization, Scenario: Restoring an object saved in a file (like session data).
        //When an object is read back from a file or network stream using ObjectInputStream,
        // JVM creates a new object internally without calling a constructor.


        System.out.println("Using Serialization and Deserialization -----------");

// Step 1: Serialize (write the object to file)
        Employee empWrite = new Employee("Rahul", "Patna");
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("employee.ser"));
            out.writeObject(empWrite);
            out.close();
            System.out.println("Object Serialized: " + empWrite);
        } catch (Exception e) {
            e.printStackTrace();
        }

// Step 2: Deserialize (read the object from file)
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("employee.ser"));
            Employee empRead = (Employee) in.readObject();
            in.close();
            System.out.println("Deserialized: " + empRead);
        } catch (Exception e) {
            e.printStackTrace();
        }




















    }
}
