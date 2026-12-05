package com.Parceltrakcing.Parcel_Service.repository.helper;

import com.Parceltrakcing.Parcel_Service.pojo.Address;
import com.Parceltrakcing.Parcel_Service.pojo.Parcel;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class ParcelRowMapper implements RowMapper<Parcel> {

    @Override
    public Parcel mapRow(ResultSet rs, int rowNum) throws SQLException {

        Address pickupAddress = new Address(
                rs.getString("pickup_building_name"),
                rs.getString("pickup_area"),
                rs.getString("pickup_city"),
                rs.getString("pickup_state"),
                rs.getString("pickup_pincode")
        );

        Address deliveryAddress = new Address(
                rs.getString("delivery_building_name"),
                rs.getString("delivery_area"),
                rs.getString("delivery_city"),
                rs.getString("delivery_state"),
                rs.getString("delivery_pincode")
        );

        return new Parcel(
                rs.getString("parcel_id"),
                rs.getString("sender_id"),
                rs.getString("receiver_name"),
                rs.getString("receiver_phone"),
                pickupAddress,
                deliveryAddress,
                rs.getString("status")
        );
    }
}
