package com.codecurve.classe_objectpkg;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountNumberOfAlphabet {

    public static void main(String[] args) {
        /*
        write a script to Count the number of alphabets in a given sentence

        i/p="Capgemini"

        o/p = {C-1,a-1,p-1,g-1,e-1,m-1,i-2,n-1}

         */



        String input="Capgemini";
        Map<Character, Long> result =
                input.chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                LinkedHashMap::new,   // keeps insertion order
                                Collectors.counting()
                        ));


        String output = result.entrySet()
                .stream()
                .map(e -> e.getKey() + "-" + e.getValue())
                .collect(Collectors.joining(","));



    }
}
