package com.Parceltrakcing.Parcel_Service.service;

import com.Parceltrakcing.Parcel_Service.pojo.ParcelRequest;
import com.Parceltrakcing.Parcel_Service.pojo.ParcelResponse;

public interface ParcelService {
    ParcelResponse createParcel(ParcelRequest request, String senderId);

    ParcelResponse getParcelById(String parcelId, String senderId);
}
