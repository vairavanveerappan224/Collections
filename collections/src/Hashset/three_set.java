package Hashset;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;

class three_set {
    public static void main(String[] args) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<String> set2 = new HashSet<>();
        HashSet<String> set3 = new HashSet<>();
        set1.add(1);
        set1.add(8);
        set2.add("hello");
        set2.add("welcome");
        set3.add("nice");
        set3.add("good");
        set3.add("welcome");
        HashSet<Object> set4 = new HashSet<>();
        set4.addAll(set1);
        set4.addAll(set2);
        set4.addAll(set3);
        for (Object b : set4) {
            System.out.print(b+" ");
        }
        set4.remove(1);//remove by value, but removing by index in only in list,in map by key.
        System.out.println("After sorted");
//        Collections.sort(set4);  for set and map .sort not used so convert to list and then sort
        for (Object b : set4) {
            System.out.print(b+" ");
        }


    }
}
