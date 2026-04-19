package com.codecurve.collectionpkg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListIteratorExample {
    public static void main(String[] args) {
        List<String> countryNames=new ArrayList<String>();

        countryNames.add("India");
        countryNames.add("Germany");
        countryNames.add("Canada");
        countryNames.add("USA");

        Iterator<String> iterator=countryNames.iterator();
        while(iterator.hasNext()){
            String country=iterator.next();
            if(country.equals("India")){
                iterator.remove();

            }
            System.out.println(iterator.next());
        }
    }
}
