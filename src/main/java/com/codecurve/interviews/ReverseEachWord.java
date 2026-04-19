package com.codecurve.interviews;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseEachWord {
    public static void main(String[] args) {
        List<String> word= Arrays.asList("alam","khan");

        word.stream().map((w)->new StringBuilder(w).reverse()).
                collect(Collectors.toList()).forEach(System.out::print);
    }
}
