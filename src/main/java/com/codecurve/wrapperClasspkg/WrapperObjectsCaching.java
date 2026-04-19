package com.codecurve.wrapperClasspkg;

public class WrapperObjectsCaching {
    public static void main(String[] args) {
        //Interger, byte, short, long
        //internally use valueOf() method for primitive to wrapper
        Integer obj1=16;
        Integer obj2=16;
        System.out.println(obj1==obj2);
        System.out.println("-------------------------------------");
        /*

        Cache boundry is -128 to 127
         */


        Integer obj3=127;
        Integer obj4=127;
        System.out.println(obj3==obj4);
    }
}
