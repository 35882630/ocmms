package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.web.rest.customer.SubTopicData;

public interface SubTopicDataService {
    SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic);
}
