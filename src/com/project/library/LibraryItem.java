package com.project.library;

public class LibraryItem {
    protected String itemId;
    protected String title;
    protected boolean isAvailable;

    public LibraryItem(String itemId,String title){
        this.itemId=itemId;
        this.title=title;
        isAvailable=true;
    }
    public boolean isAvailable(){
        return isAvailable;
    }

    public void borrowItem(){
        if(isAvailable){
            System.out.println(title+" borrowed successfully ");
            isAvailable=false;
        }
        else{
            System.out.println(title+" is not avalable");
        }

    }
    public  void returnItem(){
        isAvailable=true;
        System.out.println(title+" is returned ");

    }
    public void showDetails(){
        System.out.println("ItemId : "+itemId);
        System.out.println("Item title : "+title);
        System.out.println("item status : "+isAvailable);
    }
}
