package com.codecurve.collectionpkg;

import com.codecurve.waycreatingObject.Employee;

import java.util.ArrayList;
import java.util.Collections;

public class ListSample {

    /*
    ✅ 1. List preserves insertion order

          All List implementations maintain the order in which elements are inserted.
          Elements can be accessed by index.

    ✅ 2. List allows duplicates

          Unlike Set, List permits multiple occurrences of the same value.

    ✅ 3. List allows null values

          ArrayList & LinkedList both allow multiple null entries.

    ✅ 4. Common Implementations

          Implementation                               Highlights
          ArrayList      Fast random access (index‑based), slower insert/delete in the middle
          LinkedList     Fast insert/delete, slower random access
          Vector         Synchronized (legacy), slower
          Stack          LIFO stack based on Vector

    ✅ 5. ArrayList vs LinkedList

          ArrayList:
          Backed by dynamic array
          Best for searching/get operations (O(1))
          Poor at insert/delete in middle (shifts required)

          LinkedList:
          Backed by doubly-linked list
          Best for frequent insert/delete operations (O(1))
          Poor random access (O(n))

     */






    public static void main(String[] args) {
        ArrayList<Employee> myList=new ArrayList();

        myList.add(new Employee("Zalima","Nangloi"));
        myList.add(new Employee("John","USA"));
        myList.add(new Employee("Amar","Mumbai"));
        myList.add(new Employee("Alam","delhi"));
        myList.add(new Employee("Aliza","Dasna"));

        Collections.sort(myList);
        for(Employee emp:myList){
            System.out.println(emp.getName());
        }

        /*
        for(Object obj: myList){

            if(obj instanceof Employee){
                Employee emp = (Employee) obj;
                System.out.println(emp.getName());

            }
            else{
                System.out.println(obj);
            }
        }
         */


    }
}
