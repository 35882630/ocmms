package com.ocmms.cmms.web.rest.customer;

import com.ocmms.cmms.domain.enumeration.Topic;
import com.ocmms.cmms.service.customer.DashboardDataService;
import com.ocmms.cmms.service.customer.HomeDashboardService;
import com.ocmms.cmms.service.dto.HomeDashboardDTO;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for managing {@link com.ocmms.cmms.domain.AbcIndicator}.
 */
@RestController
@RequestMapping("/api/dashboard")
public class DashboardDataController {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardDataController.class);

    private final DashboardDataService dashboardDataService;
    private final HomeDashboardService homeDashboardService;

    public DashboardDataController(DashboardDataService dashboardDataService, HomeDashboardService homeDashboardService) {
        this.dashboardDataService = dashboardDataService;
        this.homeDashboardService = homeDashboardService;
    }

    @GetMapping("/home-notices")
    public ResponseEntity<List<HomeDashboardDTO.Notice>> getHomeNotices() {
        return ResponseEntity.ok(homeDashboardService.getActivePublicNotices());
    }

    /**
     * {@code GET  /abc-indicators} : get all the Abc Indicators.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Abc
     * Indicators in body.
     */
    @GetMapping("")
    public ResponseEntity<Map<String, MainTopic>> getAllDashboardTopics() {
        return ResponseEntity.ok(dashboardDataService.getTopicMap());
    }

    /**
     * {@code GET  /abc-indicators/:id} : get the "id" dashboardTopic.
     *
     * @param topic the id of the dashboardTopic to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the
     * dashboardTopic, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{topic}")
    public ResponseEntity<Map<String, MainTopic>> getDashboardTopic(@PathVariable("topic") String topic) {
        LOG.debug("REST request to get DashboardTopic : {}", topic);
        Map<String, MainTopic> topicMap = new HashMap<>();
        topicMap.put(topic.toLowerCase(), dashboardDataService.getMainTopicByTopic(Topic.valueOf(topic.toUpperCase())));
        return ResponseEntity.ok(topicMap);
    }
}
