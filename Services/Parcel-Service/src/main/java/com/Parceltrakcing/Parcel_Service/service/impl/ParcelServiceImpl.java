package com.Parceltrakcing.Parcel_Service.service.impl;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.Parceltrakcing.Parcel_Service.constant.Constant;
import com.Parceltrakcing.Parcel_Service.constant.ErrorCodeEnum;
import com.Parceltrakcing.Parcel_Service.exception.ParcelServiceException;
import com.Parceltrakcing.Parcel_Service.pojo.Parcel;
import com.Parceltrakcing.Parcel_Service.pojo.ParcelRequest;
import com.Parceltrakcing.Parcel_Service.pojo.ParcelResponse;
import com.Parceltrakcing.Parcel_Service.repository.interfaces.ParcelRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import  com.Parceltrakcing.Parcel_Service.service.ParcelService;
import java.util.UUID;

@Slf4j 
@Service 
@RequiredArgsConstructor 
public class ParcelServiceImpl implements ParcelService {

    private final ParcelRepository parcelRepository;

    @Override
    public ParcelResponse createParcel(ParcelRequest request, String senderId) {

            log.info("Processing parcel booking request");

            Parcel parcel = new Parcel();

            parcel.setParcelId(UUID.randomUUID().toString());
            parcel.setSenderId(senderId);

            parcel.setReceiverName(request.getReceiverName());
            parcel.setReceiverPhone(request.getReceiverPhone());

            parcel.setPickupAddress(request.getPickupAddress());
            parcel.setDeliveryAddress(request.getDeliveryAddress());

            parcel.setStatus(Constant.PARCEL_STATUS_BOOKED);

            int rowsAffected = parcelRepository.saveParcel(parcel);

            if (rowsAffected == 0) {
                log.error("Parcel creation failed");
                throw new ParcelServiceException(
                        ErrorCodeEnum.PARCEL_CREATION_FAILED.getErrorCode(),
                        ErrorCodeEnum.PARCEL_CREATION_FAILED.getErrorMessage(),
                        HttpStatus.INTERNAL_SERVER_ERROR
                );
            }

            log.info("Parcel created successfully");

            return new ParcelResponse(
                    parcel.getParcelId(),
                    parcel.getSenderId(),
                    parcel.getReceiverName(),
                    parcel.getReceiverPhone(),
                    parcel.getPickupAddress(),
                    parcel.getDeliveryAddress(),
                    parcel.getStatus()
            );
}

        @Override
        public ParcelResponse getParcelById(String parcelId, String senderId) {

        log.info("Fetching parcel details");

        Parcel parcel = parcelRepository.findByParcelId(parcelId)
                .orElseThrow(() -> new ParcelServiceException(
                        ErrorCodeEnum.PARCEL_NOT_FOUND.getErrorCode(),
                        ErrorCodeEnum.PARCEL_NOT_FOUND.getErrorMessage(),
                        HttpStatus.NOT_FOUND
                ));

        if (!parcel.getSenderId().equals(senderId)) {
                throw new ParcelServiceException(
                        ErrorCodeEnum.PARCEL_NOT_FOUND.getErrorCode(),
                        ErrorCodeEnum.PARCEL_NOT_FOUND.getErrorMessage(),
                        HttpStatus.NOT_FOUND
                );
        }

        return new ParcelResponse(
                parcel.getParcelId(),
                parcel.getSenderId(),
                parcel.getReceiverName(),
                parcel.getReceiverPhone(),
                parcel.getPickupAddress(),
                parcel.getDeliveryAddress(),
                parcel.getStatus()
        );
        }
}
