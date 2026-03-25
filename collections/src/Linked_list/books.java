package Linked_list;

import java.util.LinkedList;

public class books extends book{
    public static void main(String[] args) {
        LinkedList<book> list = new LinkedList();
        book b1=new book(1,"programing with C",1999,250);
        book b2=new book(2,"programing with Python",2011,240);
        book b3=new book(3,"programing with Java",2000,150);
    list.add(b1);list.add(b2);list.add(b3);
    for(book i:list)
      System.out.println(i.id+" "+i.name+" "+i.year+" "+i.price);
    }
}
