package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.service.OtDataSourceService;
import com.ocmms.cmms.service.OtTagConfigurationService;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.OtDataSourceDTO;
import com.ocmms.cmms.service.dto.OtTagConfigurationDTO;
import com.ocmms.cmms.web.rest.customer.SubTopicData;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class GeneralIotCustomerService implements SubTopicDataService {

    private static final Logger LOG = LoggerFactory.getLogger(GeneralIotCustomerService.class);
    private final Plc4xClientService plc4xClientService;
    private final OtDataSourceService otDataSourceService;
    private final OtTagConfigurationService otTagConfigurationService;

    public GeneralIotCustomerService(
        Plc4xClientService plc4xClientService,
        OtDataSourceService otDataSourceService,
        OtTagConfigurationService otTagConfigurationService
    ) {
        this.plc4xClientService = plc4xClientService;
        this.otDataSourceService = otDataSourceService;
        this.otTagConfigurationService = otTagConfigurationService;
    }

    @Override
    public SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData subTopicData = new SubTopicData();

        Map<String, Object> tagValues = plc4xClientService.getTagsValue(getIotAddress(dashboardSubTopic));

        subTopicData.getCategory().add(dashboardSubTopic.getSubTopic());

        if (tagValues.get(dashboardSubTopic.getSubTopic()) == null) {
            subTopicData.getValues().add(666);
        } else {
            subTopicData.getValues().add(tagValues.get(dashboardSubTopic.getSubTopic()));
        }

        return subTopicData;
    }

    public OtTagConfigurationDTO getTagAddress(DashboardSubTopicDTO dashboardSubTopic) {
        Optional<OtTagConfigurationDTO> otTagConfigurationDTOOptional = otTagConfigurationService.findOne(
            dashboardSubTopic.getOtTagName().getId()
        );
        return otTagConfigurationDTOOptional.orElse(null);
    }

    public OtDataSourceDTO getTagAddressDataSource(OtTagConfigurationDTO otTagConfigurationDTO) {
        Optional<OtDataSourceDTO> otDataSourceDTOOptional = otDataSourceService.findOne(otTagConfigurationDTO.getDataSource().getId());
        return otDataSourceDTOOptional.orElse(null);
    }

    public Map<String, Map<String, String>> getIotAddress(DashboardSubTopicDTO dashboardSubTopicDTO) {
        String tagName = dashboardSubTopicDTO.getSubTopic();
        LOG.info("tagName: {}", tagName);

        OtTagConfigurationDTO otTagConfigurationDTO = this.getTagAddress(dashboardSubTopicDTO);
        String tagAddress = otTagConfigurationDTO.getTagAddress();

        OtDataSourceDTO otDataSourceDTO = this.getTagAddressDataSource(otTagConfigurationDTO);
        String url = otDataSourceDTO.getConnectionString();
        LOG.info("tagAddress: {}", tagAddress);

        LOG.info("url: {}", url);
        Map<String, Map<String, String>> iotAddr = new HashMap<>();
        Map<String, String> tags = new HashMap<>();
        if ((url != null) & (tagAddress != null) && tagName != null) {
            tags.put(tagName, tagAddress);
            iotAddr.put(url, tags);
        }
        return iotAddr;
    }
}
