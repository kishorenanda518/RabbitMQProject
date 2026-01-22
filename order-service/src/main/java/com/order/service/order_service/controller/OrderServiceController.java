package com.order.service.order_service.controller;


import com.order.service.order_service.dto.OrderDetail;
import com.order.service.order_service.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderServiceController {
    @Autowired
    private OrderService orderService;

    @Autowired
    private StreamBridge streamBridge;

    @PostMapping
    public ResponseEntity<?> createOrder(){

        OrderDetail order = this.orderService.createOrder();

        orderCreatedNotification(order);
        return ResponseEntity.ok("order created");

    }


    public void orderCreatedNotification(OrderDetail orderDetail){

       boolean send= streamBridge.send("orderCreatedEvent-out-0",orderDetail);

       if (send){
           System.out.println("event is succesfully send to notification service");
       }else {
           System.out.println("event fail;");
       }
    }

}
