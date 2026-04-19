package com.codecurve.interviews;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortIntegerNumber {
    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(1,8,2,5,12);

        numbers.stream().sorted(Comparator.reverseOrder()).
                collect(Collectors.toList()).forEach(System.out::println);

        System.out.println("What will be the Output");
        System.out.println('j'+'a'+'b'+"c");
    }
}
