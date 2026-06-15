package com.example.orderingSystem;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordersDetails")
public class OrdersController  {
    private final OrdersRepository o=new OrdersRepository();

//    @PostMapping("/{name}/{item}")
//    public OrdersModel saveOrder(@PathVariable String name, @PathVariable String item){
//
//        return o.addOrder(name,item);
//    }

    @PostMapping
    public OrdersModel saveOrder(@RequestBody OrdersModel obj){
        return o.addOrder(obj);
    }

    @GetMapping
    public List<OrdersModel> listAll(){

        return o.getOrders();
    }
}
