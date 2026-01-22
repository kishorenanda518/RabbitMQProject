package com.notification.ser.vice.notification_service.functions;


import com.notification.ser.vice.notification_service.dto.OrderInformation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;
import java.util.function.Supplier;

@Configuration
public class NotificationService {

    @Bean
    public Supplier<String> testing(){
        return ()->"This is for the testing";
    }

    @Bean
    public Function<String,String> hello(){
        return (message)-> "This is my Message"+ message;
    }

    @Bean
    public Function<OrderInformation,String> orderNotification(){

        return orderInformation -> {

            sendNotification(orderInformation);
            System.out.println(orderInformation.getOrderId());
            System.out.println(orderInformation.getCreatedDate());
            System.out.println(orderInformation.getEmailId());
            System.out.println(orderInformation.getPrice());
            System.out.println(orderInformation.getUserPhone());
            System.out.println(orderInformation.getUserId());

            return orderInformation.getOrderId();
        };
    }

    private void sendNotification(OrderInformation orderInformation) {
    }
}
