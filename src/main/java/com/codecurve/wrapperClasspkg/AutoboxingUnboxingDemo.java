package com.codecurve.wrapperClasspkg;

public class AutoboxingUnboxingDemo {
    public static void main(String[] args) {
        Integer integer=10;
        Character character='M';

        int num=integer;
        char c=character;

        System.out.println(integer);
        System.out.println(num);

        System.out.println("--------------------------------------");

        Integer obj=null;
        int o=obj;
    }
}
