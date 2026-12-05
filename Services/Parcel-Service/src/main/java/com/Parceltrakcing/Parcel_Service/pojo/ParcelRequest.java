package com.Parceltrakcing.Parcel_Service.pojo;

import com.Parceltrakcing.Parcel_Service.constant.Constant;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ParcelRequest {

    @NotBlank(message = Constant.RECEIVER_NAME_REQUIRED)
    private String receiverName;

    @NotBlank(message = Constant.RECEIVER_PHONE_REQUIRED)
    @Pattern(regexp = Constant.RECEIVER_PHONE_PATTERN, message = Constant.INVALID_RECEIVER_PHONE)
    private String receiverPhone;

    @Valid
    @NotNull(message = Constant.PICKUP_ADDRESS_REQUIRED)
    private Address pickupAddress;

    @Valid
    @NotNull(message = Constant.DELIVERY_ADDRESS_REQUIRED)
    private Address deliveryAddress;
}