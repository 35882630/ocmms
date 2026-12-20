package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.service.RewardRecognitionQueryService;
import com.ocmms.cmms.service.criteria.RewardRecognitionCriteria;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.RewardRecognitionDTO;
import com.ocmms.cmms.web.rest.customer.SubTopicData;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.BooleanFilter;

@Service
public class RewardRecognitionCustomerService implements SubTopicDataService {

    private final RewardRecognitionQueryService rewardRecognitionQueryService;

    public RewardRecognitionCustomerService(RewardRecognitionQueryService rewardRecognitionQueryService) {
        this.rewardRecognitionQueryService = rewardRecognitionQueryService;
    }

    @Override
    public SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData<List<RewardRecognitionDTO>> subTopicData = new SubTopicData();

        BooleanFilter enabledFilter = new BooleanFilter();
        enabledFilter.setEquals(true);

        RewardRecognitionCriteria rewardRecognitionCriteria = new RewardRecognitionCriteria();
        rewardRecognitionCriteria.setEnabled(enabledFilter);

        Pageable page = PageRequest.of(0, dashboardSubTopic.getPeriodCount());

        List<RewardRecognitionDTO> rewardRecognitionS = rewardRecognitionQueryService
            .findByCriteria(rewardRecognitionCriteria, page)
            .getContent();

        subTopicData.getCategory().add(dashboardSubTopic.getSubTopic());
        subTopicData.getValues().add(rewardRecognitionS);

        return subTopicData;
    }
}
