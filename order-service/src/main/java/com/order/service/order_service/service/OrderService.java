package com.order.service.order_service.service;

import com.order.service.order_service.dto.OrderDetail;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {




    public OrderDetail createOrder(){
        OrderDetail orderDetail = new OrderDetail();
        orderDetail.setOrderID(UUID.randomUUID().toString());
        orderDetail.setEmail("kishorenanda518@gmail.com");
        orderDetail.setUserPhone("7386657730");
        orderDetail.setUserId(UUID.randomUUID().toString());
        return orderDetail;
    }


}
