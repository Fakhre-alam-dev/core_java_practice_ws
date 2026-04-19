package com.codecurve.collectionpkg;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> nums=new ArrayList<Integer>();
        List<Character> characters=new ArrayList<Character>();
        var doubleNum=new ArrayList<Double>();
        List<String> countryNames=new ArrayList<String>();

        countryNames.add("India");
        countryNames.add("Germany");
        countryNames.add("Canada");
        countryNames.add("USA");

        countryNames.add(0,"Spain");
        countryNames.set(2,"UAE");

        countryNames.addLast("Japan");


        System.out.println(countryNames);
        System.out.println(countryNames.size());

        List<String> reverse=countryNames.reversed();
        System.out.println(reverse);








    }
}
