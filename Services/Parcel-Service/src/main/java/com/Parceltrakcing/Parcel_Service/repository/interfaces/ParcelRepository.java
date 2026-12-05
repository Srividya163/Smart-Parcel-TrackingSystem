package com.Parceltrakcing.Parcel_Service.repository.interfaces;

import com.Parceltrakcing.Parcel_Service.pojo.Parcel;
import java.util.Optional;


public interface ParcelRepository {

    int saveParcel(Parcel parcel);

    Optional<Parcel> findByParcelId(String parcelId);
}
