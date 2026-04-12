package com.codecurve.classe_objectpkg;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CurrentDateAndTime {


    public static void main(String[] args) {


        LocalDateTime now = LocalDateTime.now();



        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");


        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");


        String time = now.format(timeFormatter);
        String date = now.format(dateFormatter);


        System.out.println(time);
        System.out.println(date);

    }



}
