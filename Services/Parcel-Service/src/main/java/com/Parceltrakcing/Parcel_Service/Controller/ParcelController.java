package com.Parceltrakcing.Parcel_Service.controller;

import com.Parceltrakcing.Parcel_Service.constant.Constant;
import com.Parceltrakcing.Parcel_Service.pojo.ParcelRequest;
import com.Parceltrakcing.Parcel_Service.pojo.ParcelResponse;
import com.Parceltrakcing.Parcel_Service.service.ParcelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping(Constant.PARCEL_API_BASE_PATH)
@RequiredArgsConstructor
public class ParcelController {

    private final ParcelService parcelService;

    @PostMapping
    public ParcelResponse createParcel(
        @RequestHeader(Constant.AUTHENTICATED_USER_HEADER) String senderId,
        @Valid @RequestBody ParcelRequest request) {

    log.info("Parcel booking request received for senderId: {}", senderId);

    return parcelService.createParcel(request, senderId);
}

    @GetMapping("/{parcelId}")
    public ParcelResponse getParcelById(
            @PathVariable String parcelId,
            @RequestHeader("X-Authenticated-User") String senderId) {

        log.info("Fetching parcel details for parcelId: {}", parcelId);

        return parcelService.getParcelById(parcelId, senderId);
    }
}