package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.domain.enumeration.Topic;
import com.ocmms.cmms.service.DashboardSubTopicQueryService;
import com.ocmms.cmms.service.DashboardTopicQueryService;
import com.ocmms.cmms.service.criteria.DashboardSubTopicCriteria;
import com.ocmms.cmms.service.criteria.DashboardTopicCriteria;
import com.ocmms.cmms.service.criteria.DashboardTopicCriteria.TopicFilter;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.DashboardTopicDTO;
import com.ocmms.cmms.web.rest.customer.MainTopic;
import com.ocmms.cmms.web.rest.customer.SubTopic;
import com.ocmms.cmms.web.rest.customer.SubTopicData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.LongFilter;

@Service
public class DashboardDataService {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardDataService.class);

    private final SimpMessagingTemplate messagingTemplate;
    private Map<String, MainTopic> topicMap = new HashMap<>();

    private final DashboardSubTopicQueryService dashboardSubTopicQueryService;
    private final ProductGradeCustomerService productGradeCustomerService;
    private final ProductItemCustomerService productItemCustomerService;
    private final DashboardTopicQueryService dashboardTopicQueryService;
    private final CustomerVoiceCustomerService customerVoiceCustomerService;
    private final EhssRateCustomerService ehssRateCustomerService;
    private final SafetyOperationDayCustomerService safetyOperationDayCustomerService;
    private final IncidentsTriangleService incidentsTriangleService;
    private final OnSiteHeadCountCustomerService onSiteHeadCountCustomerService;
    private final QualityIssueCustomerService qualityIssueCustomerService;
    private final OnStreamFactorCustomerService onStreamFactorCustomerService;
    private final QualityRateCustomerService qualityRateCustomerService;
    private final EffectiveCapabilityCustomerService effectiveCapabilityCustomerService;
    private final TotalFinishedGoodsCustomerService totalFinishedGoodsCustomerService;
    private final OutputPerManHourCustomerService outputPerManHourCustomerService;
    private final ElectricityIntensityCustomerService electricityIntensityCustomerService;
    private final WaterIntensityCustomerService waterIntensityCustomerService;
    private final IncidentsPerformanceService incidentsPerformanceService;
    private final ObservationHazardousFollowUpCustomerService observationHazardousFollowUpCustomerService;
    private final ObservationHazardousCompletedCustomerService observationHazardousCompletedCustomerService;
    private final LearningFromIncidentService learningFromIncidentService;
    private final GeneralIotCustomerService generalIotCustomerService;
    private final ProductionLineStatusCustomerService productionLineStatusCustomerService;
    private final ShortMessageCustomerService shortMessageCustomerService;
    private final RewardRecognitionCustomerService rewardRecognitionCustomerService;
    private final ElectricityConsumptionCustomerService electricityConsumptionCustomerService;

    public DashboardDataService(
        SimpMessagingTemplate messagingTemplate,
        DashboardSubTopicQueryService dashboardSubTopicQueryService,
        DashboardTopicQueryService dashboardTopicQueryService,
        EhssRateCustomerService ehssRateCustomerService,
        IncidentsTriangleService incidentsTriangleService,
        OnSiteHeadCountCustomerService onSiteHeadCountCustomerService,
        SafetyOperationDayCustomerService safetyOperationDayCustomerService,
        CustomerVoiceCustomerService customerVoiceCustomerService,
        QualityIssueCustomerService qualityIssueCustomerService,
        ProductGradeCustomerService productGradeCustomerService,
        ProductItemCustomerService productItemCustomerService,
        OnStreamFactorCustomerService onStreamFactorCustomerService,
        QualityRateCustomerService qualityRateCustomerService,
        EffectiveCapabilityCustomerService effectiveCapabilityCustomerService,
        TotalFinishedGoodsCustomerService totalFinishedGoodsCustomerService,
        OutputPerManHourCustomerService outputPerManHourCustomerService,
        ElectricityIntensityCustomerService electricityIntensityCustomerService,
        WaterIntensityCustomerService waterIntensityCustomerService,
        IncidentsPerformanceService incidentsPerformanceService,
        ObservationHazardousFollowUpCustomerService observationHazardousFollowUpCustomerService,
        ObservationHazardousCompletedCustomerService observationHazardousCompletedCustomerService,
        LearningFromIncidentService learningFromIncidentService,
        GeneralIotCustomerService generalIotCustomerService,
        ProductionLineStatusCustomerService productionLineStatusCustomerService,
        ShortMessageCustomerService shortMessageCustomerService,
        RewardRecognitionCustomerService rewardRecognitionCustomerService,
        ElectricityConsumptionCustomerService electricityConsumptionCustomerService
    ) {
        this.messagingTemplate = messagingTemplate;
        this.dashboardSubTopicQueryService = dashboardSubTopicQueryService;
        this.dashboardTopicQueryService = dashboardTopicQueryService;
        this.ehssRateCustomerService = ehssRateCustomerService;
        this.incidentsTriangleService = incidentsTriangleService;
        this.onSiteHeadCountCustomerService = onSiteHeadCountCustomerService;
        this.safetyOperationDayCustomerService = safetyOperationDayCustomerService;
        this.customerVoiceCustomerService = customerVoiceCustomerService;
        this.qualityIssueCustomerService = qualityIssueCustomerService;
        this.productGradeCustomerService = productGradeCustomerService;
        this.productItemCustomerService = productItemCustomerService;
        this.onStreamFactorCustomerService = onStreamFactorCustomerService;
        this.qualityRateCustomerService = qualityRateCustomerService;
        this.effectiveCapabilityCustomerService = effectiveCapabilityCustomerService;
        this.totalFinishedGoodsCustomerService = totalFinishedGoodsCustomerService;
        this.outputPerManHourCustomerService = outputPerManHourCustomerService;
        this.electricityIntensityCustomerService = electricityIntensityCustomerService;
        this.waterIntensityCustomerService = waterIntensityCustomerService;
        this.incidentsPerformanceService = incidentsPerformanceService;
        this.observationHazardousCompletedCustomerService = observationHazardousCompletedCustomerService;
        this.observationHazardousFollowUpCustomerService = observationHazardousFollowUpCustomerService;
        this.learningFromIncidentService = learningFromIncidentService;
        this.generalIotCustomerService = generalIotCustomerService;
        this.productionLineStatusCustomerService = productionLineStatusCustomerService;
        this.shortMessageCustomerService = shortMessageCustomerService;
        this.rewardRecognitionCustomerService = rewardRecognitionCustomerService;
        this.electricityConsumptionCustomerService = electricityConsumptionCustomerService;
    }

    public MainTopic getMainTopicByTopic(Topic topic) {
        return topicMap.get(topic.name().toLowerCase());
    }

    public Map<String, MainTopic> getTopicMap() {
        return topicMap;
    }

    public List<DashboardTopicDTO> getDashboardTopicByEnabledIsTrue() {
        BooleanFilter booleanFilter = new BooleanFilter();
        booleanFilter.setEquals(true);
        DashboardTopicCriteria dashboardTopicCriteria = new DashboardTopicCriteria();
        dashboardTopicCriteria.setEnabled(booleanFilter);

        Pageable page = PageRequest.of(0, 1000);
        return dashboardTopicQueryService.findByCriteria(dashboardTopicCriteria, page).getContent();
    }

    public DashboardTopicDTO getDashboardTopicByTopicAndEnabledIsTrue(Topic topic) {
        BooleanFilter booleanFilter = new BooleanFilter();
        booleanFilter.setEquals(true);

        TopicFilter topicFilter = new TopicFilter();
        topicFilter.setEquals(topic);

        DashboardTopicCriteria dashboardTopicCriteria = new DashboardTopicCriteria();
        dashboardTopicCriteria.setEnabled(booleanFilter);
        dashboardTopicCriteria.setTopic(topicFilter);
        Pageable page = PageRequest.of(0, 1000);

        return dashboardTopicQueryService.findByCriteria(dashboardTopicCriteria, page).getContent().getFirst();
    }

    public List<DashboardSubTopicDTO> getDashboardSubTopicByDashboardTopicAndEnabledIsTrue(DashboardTopicDTO dashboardTopicDTO) {
        BooleanFilter booleanFilter = new BooleanFilter();
        booleanFilter.setEquals(true);

        LongFilter longFilter = new LongFilter();
        longFilter.setEquals(dashboardTopicDTO.getId());

        DashboardSubTopicCriteria dashboardSubTopicCriteria = new DashboardSubTopicCriteria();
        dashboardSubTopicCriteria.setEnabled(booleanFilter);
        dashboardSubTopicCriteria.setDashboardTopicId(longFilter);

        Pageable page = PageRequest.of(0, 1000);
        return dashboardSubTopicQueryService.findByCriteria(dashboardSubTopicCriteria, page).getContent();
    }

    public void updateDashboardTopic(Topic topic) {
        LOG.info("Updating dashboard topic {}", topic);
        DashboardTopicDTO dashboardTopicDTO = getDashboardTopicByTopicAndEnabledIsTrue(topic);
        MainTopic mainTopic = getTopicByDashboardTopicDTO(dashboardTopicDTO);
        Map<String, MainTopic> singleTopic = new HashMap<>();
        singleTopic.put(topic.name().toLowerCase(), mainTopic);
        topicMap.put(dashboardTopicDTO.getTopic().name().toLowerCase(), mainTopic);
        //messagingTemplate.convertAndSend("/topic/dashboard", singleTopic);
    }

    public MainTopic getTopicByDashboardTopicDTO(DashboardTopicDTO dashboardTopicDTO) {
        MainTopic mainTopic = new MainTopic();
        if (dashboardTopicDTO != null) {
            mainTopic.setTitle(dashboardTopicDTO.getTitle());
            Map<String, SubTopic> subTopicMap = new HashMap<>();
            List<DashboardSubTopicDTO> dashboardSubTopics = getDashboardSubTopicByDashboardTopicAndEnabledIsTrue(dashboardTopicDTO);
            for (DashboardSubTopicDTO dashboardSubTopic : dashboardSubTopics) {
                SubTopic subTopic = new SubTopic();
                subTopic.setChartType(dashboardSubTopic.getChartType().name().toUpperCase());
                subTopic.setLegend(dashboardSubTopic.getLegend());
                subTopic.setUom(dashboardSubTopic.getUom());
                String clazz = dashboardSubTopic.getServiceClass();
                if ("com.ocmms.cmms.service.customer.EhssRateCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = ehssRateCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.SafetyOperationDayCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = safetyOperationDayCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.IncidentsTriangleService".equals(clazz)) {
                    SubTopicData subTopicData = incidentsTriangleService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.CustomerVoiceCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = customerVoiceCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.QualityIssueCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = qualityIssueCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.ProductGradeCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = productGradeCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.ProductItemCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = productItemCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.OnStreamFactorCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = onStreamFactorCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.QualityRateCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = qualityRateCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.EffectiveCapabilityCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = effectiveCapabilityCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.TotalFinishedGoodsCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = totalFinishedGoodsCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.OutputPerManHourCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = outputPerManHourCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.ElectricityIntensityCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = electricityIntensityCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.WaterIntensityCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = waterIntensityCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.IncidentsPerformanceService".equals(clazz)) {
                    SubTopicData subTopicData = incidentsPerformanceService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.ObservationHazardousFollowUpCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = observationHazardousFollowUpCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.ObservationHazardousCompletedCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = observationHazardousCompletedCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.LearningFromIncidentService".equals(clazz)) {
                    SubTopicData subTopicData = learningFromIncidentService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.OnSiteHeadCountCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = onSiteHeadCountCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.GeneralIotCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = generalIotCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.ProductionLineStatusCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = productionLineStatusCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.ShortMessageCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = shortMessageCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.RewardRecognitionCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = rewardRecognitionCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                } else if ("com.ocmms.cmms.service.customer.ElectricityConsumptionCustomerService".equals(clazz)) {
                    SubTopicData subTopicData = electricityConsumptionCustomerService.getSubTopicData(dashboardSubTopic);
                    subTopic.setCategory(subTopicData.getCategory());
                    subTopic.setValues(subTopicData.getValues());
                }
                subTopicMap.put(dashboardSubTopic.getSubTopic().toLowerCase(), subTopic);
            }
            mainTopic.setSubTopicMap(subTopicMap);
        }
        return mainTopic;
    }
}
