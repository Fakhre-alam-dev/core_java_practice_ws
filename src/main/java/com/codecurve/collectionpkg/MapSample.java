package com.codecurve.collectionpkg;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapSample {
    public static void main(String[] args) {
        HashMap<String, String> myMap=new HashMap<>();
        myMap.put("IN","India");
        myMap.put("USA","United State of America");
        myMap.put("CHN","China");
        myMap.put("UAE","United Arab Emirate");
        myMap.put("SA","Saudi Arabia");

        for(Map.Entry<String, String> map:myMap.entrySet()){
            System.out.println(map.getKey()+":"+map.getValue());
        }

        System.out.println("-----------TreeMap-----------------");

        TreeMap<String, String> myTreeMap=new TreeMap<>();
        myTreeMap.put("USA","United State of America");
        myTreeMap.put("CHN","China");
        myTreeMap.put("IN","India");
        myTreeMap.put("UAE","United Arab Emirate");
        myTreeMap.put("SA","Saudi Arabia");

        for(Map.Entry<String, String> map:myTreeMap.entrySet()){
            System.out.println(map.getKey()+":"+map.getValue());
        }

    }
}
