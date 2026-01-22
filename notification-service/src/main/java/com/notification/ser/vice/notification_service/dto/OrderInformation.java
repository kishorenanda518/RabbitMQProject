package com.notification.ser.vice.notification_service.dto;


import com.fasterxml.jackson.annotation.JsonGetter;
import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderInformation {

    private String orderId;
    private String userId;
    private String createdDate;
    private String price;
    private String emailId;
    private String userPhone;
}
