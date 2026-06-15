package com.example.orderingSystem;


import java.util.ArrayList;
import java.util.List;

public class OrdersRepository {
    private List<OrdersModel> orders=new ArrayList<>();
    private int nextId=101;

    public List<OrdersModel> getOrders(){
        return orders;
    }

    public OrdersModel addOrder(OrdersModel order){
//        OrdersModel obj=new OrdersModel();

        order.setId(nextId++);
//        obj.setName(name);
//        obj.setItem(item);
        orders.add(order);
        return order;
    }
}
