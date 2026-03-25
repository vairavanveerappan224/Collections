package hashmap;

import java.awt.print.Book;
import java.util.HashMap;
import java.util.Map;

public class book_main {
    public static void main(String[] args) {
        HashMap<Integer, book> map = new HashMap<Integer, book>();
        book b1 = new book(258, "programming in c", 250, 1996);
        book b2 = new book(147, "programming in python", 300, 2020);
        book b3 = new book(205, "programming in java", 150, 2000);
        map.put(2, b2);
        map.put(3, b3);
        map.put(1, b1);
        //traversal
        for (Map.Entry<Integer, book> m : map.entrySet()) {
            int key = m.getKey();
            book b = m.getValue();
            System.out.println(m.getKey() + "----" + m.getValue());

        }

        for (Map.Entry<Integer, book> m : map.entrySet()) {
            int key = m.getKey();
            book b = m.getValue();
            System.out.println(key + "----" + b.bookid + " " + b.bookname + " " + b.price + " " + b.year);

        }
        map.remove(1);
        System.out.println("After");
        for (Map.Entry<Integer, book> m : map.entrySet()) {
            int key = m.getKey();
            book b = m.getValue();
            System.out.println(key + "----" + b.bookid + " " + b.bookname + " " + b.price + " " + b.year);

        }
    }
}
