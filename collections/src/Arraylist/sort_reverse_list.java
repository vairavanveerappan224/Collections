package Arraylist;

import java.util.ArrayList;
import java.util.Collections;

public class sort_reverse_list {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList();
        list.add(1);
        list.add(256);
        list.add(22);
        list.add(12);
        list.add(1);
        list.add(77);
        list.add(5);
        System.out.print(list+" ");
        System.out.println();
//        System.out.println("Sort:");
//        Collections.sort(list);
//        System.out.print(list+" ");
//        System.out.println();
//        System.out.println("Reverse:");
//        Collections.reverse(list);
//        System.out.print(list+" ");

    //for reverse and sort in one line wriiten as
        System.out.println("Sorted and Reversed");
    Collections.sort(list,Collections.reverseOrder());
    System.out.print(list+" ");

    }
}
