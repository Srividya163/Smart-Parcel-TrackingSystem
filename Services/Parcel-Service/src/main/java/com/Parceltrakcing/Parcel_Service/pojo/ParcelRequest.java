package com.Parceltrakcing.Parcel_Service.pojo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ParcelRequest {

    @NotBlank(message = "Receiver name is required")
    private String receiverName;

    @NotBlank(message = "Receiver phone is required")
    @Pattern(regexp = "^[6-9][0-9]{9}$",
             message = "Invalid receiver phone number")
    private String receiverPhone;

    @Valid
    @NotNull(message = "Pickup address is required")
    private Address pickupAddress;

    @Valid
    @NotNull(message = "Delivery address is required")
    private Address deliveryAddress;
}