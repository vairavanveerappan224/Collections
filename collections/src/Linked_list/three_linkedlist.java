package Linked_list;

import java.util.Iterator;
import java.util.LinkedList;

public class three_linkedlist {
    public static void main(String[] args) {
        LinkedList list_1 = new LinkedList();
        LinkedList list_2 = new LinkedList();
        LinkedList list_3 = new LinkedList();
        list_1.add(1);
        list_1.add(2);
        list_1.add(3);
        list_1.add(4);
        list_1.add(5);
        list_2.add(1);
        list_2.add(1);
        list_2.add(2);
        list_3.add(3);
        list_3.add(4);
        list_3.add(5);
        list_3.add(6);
        list_3.add(7);
        list_3.add(8);
        list_3.add(9);
        list_3.add(10);
        list_1.addAll(list_2);
        list_1.addAll(list_3);
        Iterator iterator = list_1.iterator();
        while(iterator.hasNext()){
            System.out.print(iterator.next()+" ");
        }

    }

}
