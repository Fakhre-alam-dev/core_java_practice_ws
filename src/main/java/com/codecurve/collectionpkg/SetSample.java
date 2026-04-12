package com.codecurve.collectionpkg;

import com.codecurve.waycreatingObject.Employee;

import java.util.HashSet;
import java.util.TreeSet;

public class SetSample {
    public static void main(String[] args) {
        HashSet<Employee> mySet=new HashSet<>();
        mySet.add(new Employee("John", "England"));
        mySet.add(new Employee("Alex", "USA"));
        mySet.add(new Employee("Alex", "USA"));
        mySet.add(new Employee("Alex", "USA"));
        mySet.add(new Employee("Zia", "INDIA"));


        for(Employee emp:mySet){
            System.out.println(emp.getName());
            System.out.println(emp.hashCode());
        }


        System.out.println("------------------------TreeMap-----------------------------");
        TreeSet<Employee> myTreeSet=new TreeSet<>();
        myTreeSet.add(new Employee("John", "England"));
        myTreeSet.add(new Employee("Alex", "USA"));
        myTreeSet.add(new Employee("Alex", "USA"));
        myTreeSet.add(new Employee("Alex", "USA"));
        myTreeSet.add(new Employee("Zia", "INDIA"));

        for(Employee emp:myTreeSet){
            System.out.println(emp.getName());
            System.out.println(emp.hashCode());
        }


    }
}
