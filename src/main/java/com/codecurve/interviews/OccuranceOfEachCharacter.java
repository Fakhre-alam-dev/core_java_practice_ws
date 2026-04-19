package com.codecurve.interviews;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OccuranceOfEachCharacter {
    public static void main(String[] args) {
        String name="Aliza shaikh";


        //here I have ignored space
        Map<Character, Long> occurance = name.chars().mapToObj(c -> (char) c).filter(c->c!=' ')
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        occurance.forEach((k,v)-> System.out.println(k+"---->"+v));
    }
}
