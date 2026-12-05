package com.Parceltrakcing.Parcel_Service.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Parcel {

    private String parcelId;
    private String senderId;
    private String receiverName;
    private String receiverPhone;
    private Address pickupAddress;
    private Address deliveryAddress;
    private String status;
}