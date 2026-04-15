package com.project.library;

public class Magzine extends  LibraryItem{
    private int issueNumber;
    public Magzine(String itemId,String title,int issueNumber){
        super(itemId,title);
        this.issueNumber=issueNumber;
    }
    @Override
    public void showDetails(){
        super.showDetails();
        System.out.println("issueNumber : "+issueNumber);

    }
}
