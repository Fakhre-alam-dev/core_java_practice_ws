package com.codecurve.collectionpkg;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ImmutableListDemo {
    public static void main(String[] args) {
        List<Integer> accountNums=new ArrayList<>();
        accountNums.add(2804);
        accountNums.add(8097);
        accountNums.add(1828);

        //make List immutable
        accountNums=Collections.unmodifiableList(accountNums);
        List<Integer> unModifiebleList = List.of(2804, 499, 7888);
        addTenDollers(unModifiebleList);



    }

    public static List<Integer> addTenDollers(List<Integer> accountNums){
        accountNums.add(6263);
       for(Integer account:accountNums){
           System.out.println("Ten dollers credited to the account :"+account);
       }
       return accountNums;
    }
}
