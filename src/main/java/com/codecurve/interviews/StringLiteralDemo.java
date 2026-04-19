package com.codecurve.interviews;

public class StringLiteralDemo {
    public static void main(String[] args) {
        String s="abc"+"xyz";
        System.out.println("How Many Object created in SCPA");
        /*
2. Object Creation Breakdown
During compilation:
JVM sees only one string literal → "abcxyz"

During runtime:
JVM checks SCP:

"abcxyz" does not exist yet
✅ Creates one String object in SCP
s points to that object


      if(true){
            break;
        }

        break will used inside loop only not in if condition
         */


    }


}
