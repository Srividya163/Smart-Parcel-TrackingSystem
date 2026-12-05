package com.Parceltrakcing.Parcel_Service.constant;

public final class Constant {

    public static final String PARCEL_API_BASE_PATH = "/v1/parcels";
    public static final String AUTHENTICATED_USER_HEADER = "X-Authenticated-User";
    public static final String PARCEL_STATUS_BOOKED = "BOOKED";

    public static final String BUILDING_NAME_REQUIRED = "Building name is required";
    public static final String AREA_REQUIRED = "Area is required";
    public static final String CITY_REQUIRED = "City is required";
    public static final String STATE_REQUIRED = "State is required";
    public static final String PINCODE_REQUIRED = "Pincode is required";
    public static final String PINCODE_PATTERN = "^[0-9]{6}$";
    public static final String INVALID_PINCODE = "Invalid pincode";

    public static final String RECEIVER_NAME_REQUIRED = "Receiver name is required";
    public static final String RECEIVER_PHONE_REQUIRED = "Receiver phone is required";
    public static final String RECEIVER_PHONE_PATTERN = "^[6-9][0-9]{9}$";
    public static final String INVALID_RECEIVER_PHONE = "Invalid receiver phone number";
    public static final String PICKUP_ADDRESS_REQUIRED = "Pickup address is required";
    public static final String DELIVERY_ADDRESS_REQUIRED = "Delivery address is required";

    private Constant() {
    }
}
