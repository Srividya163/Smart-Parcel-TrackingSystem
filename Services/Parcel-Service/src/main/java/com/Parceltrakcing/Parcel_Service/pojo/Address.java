package com.Parceltrakcing.Parcel_Service.pojo;

import com.Parceltrakcing.Parcel_Service.constant.Constant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    @NotBlank(message = Constant.BUILDING_NAME_REQUIRED)
    private String buildingName;

    @NotBlank(message = Constant.AREA_REQUIRED)
    private String area;

    @NotBlank(message = Constant.CITY_REQUIRED)
    private String city;

    @NotBlank(message = Constant.STATE_REQUIRED)
    private String state;

    @NotBlank(message = Constant.PINCODE_REQUIRED)
    @Pattern(regexp = Constant.PINCODE_PATTERN, message = Constant.INVALID_PINCODE)
    private String pincode;
}

