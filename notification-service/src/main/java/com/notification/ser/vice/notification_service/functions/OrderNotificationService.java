package com.notification.ser.vice.notification_service.functions;

import com.notification.ser.vice.notification_service.dto.OrderDetail;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Configuration
public class OrderNotificationService {

    @Bean
    // Corrected function name to match the application.properties
    public Function<OrderDetail, String> orderEventReceiver() {
        return (orderDetail -> {
            System.out.println("sending notification to user");
            logicToSendEmailMessageToUser(orderDetail.getEmail(), orderDetail.getUserId());
            return "order notification successfully sent";
        });
    }

    private void logicToSendEmailMessageToUser(String email, String userId) {
        System.out.println("sending email to " + email);
        System.out.println("sending message to " + userId);
    }
}
