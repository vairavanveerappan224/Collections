package Hashset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

public class list_to_set {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(22);
        list.add(3);
        list.add(21);
        list.add(3);
        list.add(66);
       // Iterator<Integer> iterator = list.iterator();
        System.out.println("Before Converting");
        System.out.println();
        for(Integer i:list)
            System.out.print(i+" ");
        HashSet<Integer> set = new HashSet<>();
        set.addAll(list);
        System.out.println();
        System.out.println("After Converting");
        for(Integer i:set)
            System.out.print(i+" ");

        System.out.println();
        System.out.println("After Sorting");
        ArrayList<Integer> list1 = new ArrayList<>();
        list1.addAll(set);
        Collections.sort(list1);
        for(Integer i:list1)
            System.out.print(i+" ");
    }
}
