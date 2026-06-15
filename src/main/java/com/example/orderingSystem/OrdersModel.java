package com.example.orderingSystem;

public class OrdersModel {
    private int id;
    private String item;
    private String name;

    public void setId(int id){
        this.id=id;
    }
    public int getId(){
        return id;
    }

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }

    public void setItem(String item){
        this.item=item;
    }
    public String getItem(){
        return item;
    }
}
