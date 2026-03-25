package Linked_hashset;
import java.util.LinkedHashSet;

public class three_linkedhashset {
    public static void main(String[] args) {
        LinkedHashSet<Integer> set1 = new LinkedHashSet<>();
        LinkedHashSet<String> set2 = new LinkedHashSet<>();
        LinkedHashSet<String> set3 = new LinkedHashSet<>();
        set1.add(1);
        set1.add(8);
        set2.add("hello");
        set2.add("welcome");
        set3.add("nice");
        set3.add("good");
        set3.add("welcome");
        LinkedHashSet<Object> set4 = new LinkedHashSet<>();
        set4.addAll(set1);
        set4.addAll(set2);
        set4.addAll(set3);
        set4.add(1);
        for (Object b : set4) {
            System.out.print(b+" ");
        }


    }
}



