package com.codecurve.waycreatingObject;

import java.io.Serializable;

public class Employee implements Serializable,  Cloneable,Comparable<Employee>{
    private String name;
    private String address;


    public Employee(String name, String address) {
        this.name = name;
        this.address = address;
    }


    public static Employee getInstance() {
        return new Employee();  // Controlled creation
    }


    public Employee() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }



    public void setAddress(String address) {
        this.address = address;
    }



    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Employee && name.equals(((Employee) obj).getName());
    }




    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }


    @Override
    public Employee clone() {
        try {
            Employee clone = (Employee) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    @Override
    public int compareTo(Employee o) {
        return name.compareTo(o.name);
    }
}
