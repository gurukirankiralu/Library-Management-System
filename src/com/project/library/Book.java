package com.project.library;

public class Book extends LibraryItem{
    private String author;
    public Book(String itemID,String title,String author){
        super(itemID,title);
        this.author=author;
    }
    @Override
    public void showDetails(){
        super.showDetails();
        System.out.println("author : "+author);

    }


}
