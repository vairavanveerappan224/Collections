package Arraylist;
public class student {
    int roll_no;
    String name;
    int age;
    student()
    {

    }
    student(int roll_no, String name, int age) {
        this.roll_no = roll_no;
        this.name = name;
        this.age = age;

    }
    void dispaly()
    {
        System.out.println("Roll no is "+roll_no);
        System.out.println("Name is "+name);
        System.out.println("Age is "+age);

    }


}
