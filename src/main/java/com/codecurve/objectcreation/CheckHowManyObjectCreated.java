package com.codecurve.objectcreation;

public class CheckHowManyObjectCreated {
    public static void main(String[] args) {

        /*
        How many objects are created in String constant pool area?
        String s="abc"+"xyz";

        Compile‑time behavior:
        Because both "abc" and "xyz" are string literals,
        and the + operator is used at compile time, the Java compiler performs constant folding.

        🔢 Final count
           If "abc" and "xyz" already existed → 1 object ("abcxyz").
           If they did not exist before → 3 objects ("abc", "xyz", "abcxyz").
         */


        String s="abc"+"xyz";
        System.out.println(s);//output: abcxyz

    }
}
