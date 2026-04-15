package com.project.library;

public class LibraryManagementSystem {
    public static void main(String[]args){
        Book b1=new Book("isebook1","java","jams");
        Magzine m1=new Magzine("isemagzine","java fun",10);
        Student s1=new Student("ps001","guru");
        Professor p1=new Professor("ps221","kunal");
        s1.borrow(b1);
        //p1.borrow(m1);
        s1.borrow(b1);
        p1.borrow(b1);
        s1.showBorrowedItem();

    }
}
