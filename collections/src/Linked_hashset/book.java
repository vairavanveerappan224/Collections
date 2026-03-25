package Linked_hashset;

import java.util.HashSet;
import java.util.LinkedHashSet;

class books {
    int id;
    String name;
    int year;
    int price;
    public books(int id,String name,int year,int price)
    {
        this.id=id;
        this.name=name;
        this.year=year;
        this.price=price;
    }
    void display()
    {
        System.out.println("id:"+id+" name:"+name+" year:"+year+" price:"+price);
    }
}
public class book {
    public static void main(String[] args) {

        LinkedHashSet<books> set = new LinkedHashSet<>();
        books b1 = new books(1, "programing with C", 1999, 250);
        books b2 = new books(2, "programing with Python", 2011, 240);
        books b3 = new books(3, "programing with Java", 2000, 150);
        books b4 = new books(3, "programing with Java", 2000, 150);
        set.add(b1);
        set.add(b2);
        set.add(b3);
        set.add(b4);
        for(books b:set)
            b.display();
        System.out.println(set);

    }
}

