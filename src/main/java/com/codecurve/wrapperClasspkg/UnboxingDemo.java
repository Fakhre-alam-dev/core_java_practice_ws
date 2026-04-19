package com.codecurve.wrapperClasspkg;

public class UnboxingDemo {
    public static void main(String[] args) {
        int  num=10;
        //boxing
        Integer integer1=Integer.valueOf(num);
        Double doubleObj1=Double.valueOf("6777.99");
        Long longObj1=Long.valueOf("899999");


        //Unboxing
        int num1 = integer1.intValue();
        System.out.println(num);

        double v = doubleObj1.doubleValue();
        System.out.println(v);

        //parsing
        int nums=Integer.parseInt("10");
        System.out.println(nums);
    }
}
