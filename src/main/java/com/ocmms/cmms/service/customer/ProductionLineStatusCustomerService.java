package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.service.DashboardSubTopicQueryService;
import com.ocmms.cmms.service.ProcessOrderQueryService;
import com.ocmms.cmms.service.criteria.DashboardSubTopicCriteria;
import com.ocmms.cmms.service.criteria.ProcessOrderCriteria;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.ProcessOrderDTO;
import com.ocmms.cmms.web.rest.customer.SubTopicData;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.StringFilter;

@Service
public class ProductionLineStatusCustomerService implements SubTopicDataService {

    private static final Logger LOG = LoggerFactory.getLogger(ProductionLineStatusCustomerService.class);

    private final GeneralIotCustomerService generalIotCustomerService;
    private final DashboardSubTopicQueryService dashboardSubTopicQueryService;
    private final ProcessOrderQueryService processOrderQueryService;

    public ProductionLineStatusCustomerService(
        GeneralIotCustomerService generalIotCustomerService,
        DashboardSubTopicQueryService dashboardSubTopicQueryService,
        ProcessOrderQueryService processOrderQueryService
    ) {
        this.generalIotCustomerService = generalIotCustomerService;
        this.dashboardSubTopicQueryService = dashboardSubTopicQueryService;
        this.processOrderQueryService = processOrderQueryService;
    }

    public String getProductLinePO(DashboardSubTopicDTO dashboardSubTopicDTO) {
        StringFilter legendFilter = new StringFilter();
        legendFilter.setEquals(dashboardSubTopicDTO.getLegend());

        StringFilter subTopicFilter = new StringFilter();
        subTopicFilter.setEquals("PO");

        DashboardSubTopicCriteria dashboardSubTopicCriteria = new DashboardSubTopicCriteria();
        dashboardSubTopicCriteria.setLegend(legendFilter);
        dashboardSubTopicCriteria.setSubTopic(subTopicFilter);
        Pageable page = PageRequest.of(0, 1);

        List<DashboardSubTopicDTO> poDashboardSubTopicDTOS = dashboardSubTopicQueryService
            .findByCriteria(dashboardSubTopicCriteria, page)
            .getContent();

        if (poDashboardSubTopicDTOS.isEmpty()) {
            return null;
        } else {
            return generalIotCustomerService.getSubTopicData(poDashboardSubTopicDTOS.getFirst()).getValues().getFirst().toString();
        }
    }

    @Override
    public SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData subTopicData = new SubTopicData();
        String po = getProductLinePO(dashboardSubTopic);
        LOG.info("PO {}", po);
        if ((po != null) & !po.equals("666")) {
            StringFilter processOrderFilter = new StringFilter();
            processOrderFilter.setEquals(po);

            ProcessOrderCriteria processOrderCriteria = new ProcessOrderCriteria();
            processOrderCriteria.setProcessOrder(processOrderFilter);
            Pageable page = PageRequest.of(0, 1);

            List<ProcessOrderDTO> processOrderDTOS = processOrderQueryService.findByCriteria(processOrderCriteria, page).getContent();

            if (processOrderDTOS.isEmpty()) {
                subTopicData.getCategory().add(dashboardSubTopic.getSubTopic());
                subTopicData.getValues().add("");
            } else {
                if (dashboardSubTopic.getSubTopic().toLowerCase().equals("poplan")) {
                    subTopicData.getCategory().add(dashboardSubTopic.getSubTopic());
                    subTopicData.getValues().add(processOrderDTOS.getFirst().getQuantity());
                } else if (dashboardSubTopic.getSubTopic().toLowerCase().equals("pocustomer")) {
                    subTopicData.getCategory().add(dashboardSubTopic.getSubTopic());
                    if (processOrderDTOS.getFirst().getCustomer() == null) {
                        subTopicData.getValues().add("******");
                    } else {
                        subTopicData.getValues().add(processOrderDTOS.getFirst().getCustomer().getOrgName());
                    }
                } else if (dashboardSubTopic.getSubTopic().toLowerCase().equals("product")) {
                    subTopicData.getCategory().add(dashboardSubTopic.getSubTopic());
                    subTopicData.getValues().add(processOrderDTOS.getFirst().getGrade() + "-" + processOrderDTOS.getFirst().getColor());
                }
            }
        } else {
            subTopicData.getCategory().add(dashboardSubTopic.getSubTopic());
            subTopicData.getValues().add("666");
        }
        return subTopicData;
    }
}
