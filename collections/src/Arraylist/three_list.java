package Arraylist;

import java.util.ArrayList;

public class three_list {
    public static void main(String[] args) {
        ArrayList<String> list_1 = new ArrayList<>();
        ArrayList<Integer> list_2 = new ArrayList<>();
        ArrayList<String> list_3 = new ArrayList<>();

        list_1.add("hello");
        list_1.add("hell");
        list_1.add("he");

        list_2.add(1);
        list_2.add(55);

        list_3.add("welcome");

        //  list_1.addAll(list_2);  // This gives error (different data types)
        //  list_2.addAll(list_3);  // Same issue

        list_1.addAll(list_3);  // Both are String lists

        System.out.println(list_1);

        //to combine list 2 use all type
        ArrayList list_4 = new ArrayList<>();
        list_4.addAll(list_1);
        list_4.addAll(list_2);
        System.out.println(list_4);
    }
}
