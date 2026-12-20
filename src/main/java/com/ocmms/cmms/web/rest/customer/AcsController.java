package com.ocmms.cmms.web.rest.customer;

import com.ocmms.cmms.service.customer.DoorAccessEventCustomerService;
import com.ocmms.cmms.service.customer.OnSiteHeadCountCustomerService;
import com.ocmms.cmms.service.dto.DoorAccessEventDTO;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/acs")
public class AcsController {

    private final DoorAccessEventCustomerService doorAccessEventCustomerService;
    private final OnSiteHeadCountCustomerService onSiteHeadCountCustomerService;

    public AcsController(
        DoorAccessEventCustomerService doorAccessEventCustomerService,
        OnSiteHeadCountCustomerService onSiteHeadCountCustomerService
    ) {
        this.doorAccessEventCustomerService = doorAccessEventCustomerService;
        this.onSiteHeadCountCustomerService = onSiteHeadCountCustomerService;
    }

    // Query Parameter: /api?starttime=2026-08-20T14:30:00+08:00
    @GetMapping("/events")
    public List<DoorAccessEventDTO> getTime(
        @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssXXX") @RequestParam OffsetDateTime startTime,
        @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssXXX") @RequestParam OffsetDateTime endTime
    ) {
        return doorAccessEventCustomerService.getEvents(startTime, endTime);
    }

    @GetMapping("/count")
    public ResponseEntity<?> getGroupPerson() {
        return ResponseEntity.ok(onSiteHeadCountCustomerService.getGroupOrgPersonTypeCount());
    }
}
