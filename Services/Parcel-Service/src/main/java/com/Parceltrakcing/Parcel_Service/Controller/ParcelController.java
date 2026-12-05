package com.Parceltrakcing.Parcel_Service.Controller;

import com.Parceltrakcing.Parcel_Service.pojo.ParcelRequest;
import com.Parceltrakcing.Parcel_Service.pojo.ParcelResponse;
import com.Parceltrakcing.Parcel_Service.service.ParcelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/v1/parcels")
@RequiredArgsConstructor
public class ParcelController {

    private final ParcelService parcelService;

    @PostMapping
    public ParcelResponse createParcel(
        @RequestHeader("X-Authenticated-User") String senderId,
        @Valid @RequestBody ParcelRequest request) {

    log.info("Parcel booking request received for senderId: {}", senderId);

    return parcelService.createParcel(request, senderId);
}
}