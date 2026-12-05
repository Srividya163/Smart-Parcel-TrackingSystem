package com.Parceltrakcing.Parcel_Service.repository.impl;

import com.Parceltrakcing.Parcel_Service.constant.Constant;
import com.Parceltrakcing.Parcel_Service.pojo.Address;
import com.Parceltrakcing.Parcel_Service.pojo.Parcel;
import com.Parceltrakcing.Parcel_Service.repository.interfaces.ParcelRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
import com.Parceltrakcing.Parcel_Service.repository.helper.ParcelRowMapper;


@Slf4j
@Repository
@RequiredArgsConstructor
public class ParcelRepositoryImpl implements ParcelRepository {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private final ParcelRowMapper parcelRowMapper;

   
@Override
public int saveParcel(Parcel parcel) {

    String sql = """
            INSERT INTO parcels_db (
                parcel_id, sender_id, receiver_name, receiver_phone,
                pickup_building_name, pickup_area,
                pickup_city, pickup_state, pickup_pincode,
                delivery_building_name, delivery_area,
                delivery_city, delivery_state,
                delivery_pincode, status
            )
            VALUES (
                :parcelId, :senderId, :receiverName, :receiverPhone,
                :pickupBuilding, :pickupArea,
                :pickupCity, :pickupState, :pickupPincode,
                :deliveryBuilding, :deliveryArea,
                :deliveryCity, :deliveryState,
                :deliveryPincode, :status
            )
            """;

    MapSqlParameterSource params = new MapSqlParameterSource();

    params.addValue("parcelId", parcel.getParcelId());
    params.addValue("senderId", parcel.getSenderId());
    params.addValue("receiverName", parcel.getReceiverName());
    params.addValue("receiverPhone", parcel.getReceiverPhone());

    // Pickup address
   Address pickup = parcel.getPickupAddress();

    params.addValue("pickupBuilding", pickup.getBuildingName());
    params.addValue("pickupArea", pickup.getArea());
    params.addValue("pickupCity", pickup.getCity());
    params.addValue("pickupState", pickup.getState());
    params.addValue("pickupPincode", pickup.getPincode());

    // Delivery address
    Address delivery = parcel.getDeliveryAddress();

    params.addValue("deliveryBuilding", delivery.getBuildingName());
    params.addValue("deliveryArea", delivery.getArea());
    params.addValue("deliveryCity", delivery.getCity());
    params.addValue("deliveryState", delivery.getState());
    params.addValue("deliveryPincode", delivery.getPincode());

    params.addValue("status", parcel.getStatus());

    int rowsAffected = namedParameterJdbcTemplate.update(sql, params);

    log.info("Parcel repository insert completed");

    return rowsAffected;
}
    @Override
    public Optional<Parcel> findByParcelId(String parcelId) {

        String sql = """
                SELECT *
                FROM parcels_db
                WHERE parcel_id = :parcelId
                """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("parcelId", parcelId);

        List<Parcel> parcels = namedParameterJdbcTemplate.query(
                sql,
                params,
                parcelRowMapper
        );

    return parcels.stream().findFirst();
}
}
