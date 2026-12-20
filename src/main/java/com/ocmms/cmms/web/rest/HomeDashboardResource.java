package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.security.SecurityUtils;
import com.ocmms.cmms.service.customer.HomeDashboardService;
import com.ocmms.cmms.service.dto.HomeDashboardDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/home-dashboard")
public class HomeDashboardResource {

    private final HomeDashboardService homeDashboardService;

    public HomeDashboardResource(HomeDashboardService homeDashboardService) {
        this.homeDashboardService = homeDashboardService;
    }

    @GetMapping
    public ResponseEntity<HomeDashboardDTO> getHomeDashboard() {
        String login = SecurityUtils.getCurrentUserLogin().orElseThrow(() -> new AccessDeniedException("Authenticated user is required."));
        return ResponseEntity.ok(homeDashboardService.getDashboard(login));
    }
}
