package Linked_list;

public class book {
    int id;
    String name;
    int year;int price;
    book()
    {}
    book(int id,String name,int year,int price){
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
