package com.project.library;

public class User {
    protected  String userId;
    protected  String name;
    protected int maxBorrowLimit=1;
    private LibraryItem borrowedItem;

    public User(String userId,String name){
        this.userId=userId;
        this.name=name;
        this.borrowedItem=null;
    }
    public void borrow(LibraryItem item){
        if(borrowedItem!=null){
            System.out.println(name+" is already borrowed an item . return it then borrow new one !");
        }
        else if(item.isAvailable()){
            borrowedItem=item;
            item.borrowItem();
        }
        else{
            System.out.println("the given item is not available in stack");
        }

    }
    public void returnItem(){
        if(borrowedItem==null){
            System.out.println(name+" has not borrowed any item ");
        }
        else {
            borrowedItem.returnItem();
            borrowedItem=null;
        }

    }
    public void showBorrowedItem(){
        if (borrowedItem==null){
            System.out.println(name+ "has no borrowed item");
        }
        else{
            System.out.println(name +" has borrowd :");
            borrowedItem.showDetails();
        }
    }

}
