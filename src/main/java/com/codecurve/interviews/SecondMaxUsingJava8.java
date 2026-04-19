package com.codecurve.interviews;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SecondMaxUsingJava8 {
    public static void main(String[] args) {
        List<Integer> number= Arrays.asList(8,2,7,1,0,7);

        List<String> words=Arrays.asList("alam","alam","akber","hasan");

        Integer secondMax = number.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(secondMax);

        System.out.println("-----------Occurance----------------------------");
        Map<String, Long> word = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        word.forEach((k,v)-> System.out.println(k+"--------------->"+v));

        System.out.println("----------max occurance------------------------");
        Map<String, Long> maxOccur = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Map.Entry<String, Long> stringLongEntry = maxOccur.entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
        System.out.println(stringLongEntry);

        System.out.println("--------------------Find min/max using java 8--------------------------------------");
        Integer imax = number.stream().max(Integer::compareTo).get();
        System.out.println(imax);

        System.out.println("-------------Find Duplicate Element from List----------------------");
        Set<Integer> seen=new HashSet<>();
        number.stream().filter((num)->!seen.add(num)).collect(Collectors.toSet()).forEach(System.out::println);

        System.out.println("----------------------------OR---------------------------------------------");
        number.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(e->e.getValue()>1).map(Map.Entry::getKey).forEach(System.out::println);


    }
}
