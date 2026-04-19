package com.codecurve.collectionpkg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortingDemo {
    public static void main(String[] args) {
        List<Integer> numbers=new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(0);
        numbers.add(5);

        Collections.sort(numbers);
        System.out.println(numbers);
        Collections.sort(numbers, Comparator.reverseOrder());
        System.out.println(numbers);

        System.out.println("------------------------------------");

        List<String> countryNames=new ArrayList<String>();

        countryNames.add("India");
        countryNames.add("Germany");
        countryNames.add("Canada");
        countryNames.add("USA");

        countryNames.sort(Comparator.naturalOrder());
        System.out.println(countryNames);


    }
}
