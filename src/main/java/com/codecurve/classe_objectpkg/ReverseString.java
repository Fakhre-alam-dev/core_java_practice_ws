package com.codecurve.classe_objectpkg;

public class ReverseString {

    //Write a script to Reverse a string="Capgemini Training"

    public static void main(String[] args) {

        String msg = "Capgemini Training";
        String[] words = msg.split(" ");
        StringBuilder result = new StringBuilder();

        for (String w : words) {
            result.append(new StringBuilder(w).reverse());
            result.append(" ");
        }

        System.out.println(result.toString());

    }
}
