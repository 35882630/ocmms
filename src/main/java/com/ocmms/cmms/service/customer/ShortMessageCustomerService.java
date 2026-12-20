package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.service.ShortMessageQueryService;
import com.ocmms.cmms.service.criteria.ShortMessageCriteria;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.ShortMessageDTO;
import com.ocmms.cmms.web.rest.customer.SubTopicData;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.BooleanFilter;

@Service
public class ShortMessageCustomerService implements SubTopicDataService {

    private final ShortMessageQueryService shortMessageQueryService;

    public ShortMessageCustomerService(ShortMessageQueryService shortMessageQueryService) {
        this.shortMessageQueryService = shortMessageQueryService;
    }

    @Override
    public SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData<List<ShortMessageDTO>> subTopicData = new SubTopicData();

        BooleanFilter enabledFilter = new BooleanFilter();
        enabledFilter.setEquals(true);

        ShortMessageCriteria shortMessageCriteria = new ShortMessageCriteria();
        shortMessageCriteria.setEnabled(enabledFilter);

        Pageable page = PageRequest.of(0, dashboardSubTopic.getPeriodCount());

        List<ShortMessageDTO> shortMessageDTOS = shortMessageQueryService.findByCriteria(shortMessageCriteria, page).getContent();

        subTopicData.getCategory().add(dashboardSubTopic.getSubTopic());
        subTopicData.getValues().add(shortMessageDTOS);

        return subTopicData;
    }
}
