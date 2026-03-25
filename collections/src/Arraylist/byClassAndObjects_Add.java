package Arraylist;
import java.util.ArrayList;
import java.util.List;
import java.util.*;
public class byClassAndObjects_Add extends student {
    public static void main(String[] args) {


        student s1 = new student(1, "Jack", 18);
        student s2 = new student(2, "Jill", 19);
        student s3 = new student(3, "John", 20);
        ArrayList<student> list = new ArrayList();
        list.add(s1);
        list.add(s2);
        list.add(s3);
        System.out.println("------------------------------");
        s1.dispaly();
        s2.dispaly();
        s3.dispaly();
        System.out.println("-----------------------------");
        Iterator itr = list.iterator();//getting the Iterator
        while (itr.hasNext()) {//check if iterator has the elements
            System.out.println(itr.next());//printing the element and move to next
        }
        System.out.println("-----------------------------");
        Iterator i = list.iterator();
        //traversing elements of ArrayList object
        while (i.hasNext()) {
            student st = (student) i.next();
            System.out.println(st.roll_no + " " + st.name + " " + st.age);
        }
        System.out.println("-----------------------------");
        for (student s : list) {
            System.out.println(s.roll_no + " " + s.name + " " + s.age);
        }

    }
}