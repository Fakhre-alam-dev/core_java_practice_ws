package com.codecurve.wrapperClasspkg;

public class BoxingDemo {
    public static void main(String[] args) {
        int num=16;
        /*
        Autoboxing means converting primitive type to wrapper class Object
         */
        //Approach-1 - with the help of constructor
        Integer integer=new Integer(num);
        Double doubleObj=new Double(3.14);
        Long longObj=new Long("9999999");

        //Approach-2 - with the help of valueOf() method
        Integer integer1=Integer.valueOf(num);
        Double doubleObj1=Double.valueOf("6777.99");
        Long longObj1=Long.valueOf("899999");

        /*
        if we want to convert String representation value to int(primitive) type
        then we use parseInt() method
         */
       int num1= Integer.parseInt("899");
        System.out.println(num1);

        /*
        if we want to convert primitive type to wrapper class object type
        then we use valueOf() method;
         */
      Integer integer3=  Integer.valueOf(num1);
        System.out.println(integer3);



    }
}
