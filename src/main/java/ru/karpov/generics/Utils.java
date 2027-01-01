package ru.karpov.generics;

import java.util.List;

public class Utils {

    public static <T> void printList(List<T> list){
        for (T elem : list){
            System.out.println(elem);
        }
    }
}
