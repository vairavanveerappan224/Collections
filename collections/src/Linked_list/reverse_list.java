package Linked_list;

import java.util.Iterator;
import java.util.LinkedList;

public class reverse_list {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList();
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");
        list.add("e");
        list.add("f");
        list.add("g");
        list.add("h");
        list.add("i");
        list.add("j");
        System.out.print(list+" ");
        System.out.println();
        Iterator<String> iterator = list.descendingIterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next()+" ");
        }
    }
}
