package com.codecurve.collectionpkg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ArrayListListIteratorExample {
    public static void main(String[] args) {
        List<String> countryNames=new ArrayList<String>();

        countryNames.add("India");
        countryNames.add("Germany");
        countryNames.add("Canada");
        countryNames.add("USA");


        ListIterator<String> iterator = countryNames.listIterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Traverse backwards
        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }




    }
}
