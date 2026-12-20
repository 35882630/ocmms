package com.ocmms.cmms.service.customer;

import com.alibaba.fastjson2.JSON;
import com.hikvision.artemis.sdk.ArtemisHttpUtil;
import com.hikvision.artemis.sdk.config.ArtemisConfig;
import com.ocmms.cmms.service.ArtemisConfigurationQueryService;
import com.ocmms.cmms.service.ArtemisConfigurationService;
import com.ocmms.cmms.service.criteria.ArtemisConfigurationCriteria;
import com.ocmms.cmms.service.dto.ArtemisConfigurationDTO;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.BooleanFilter;

@Service
public class ArtemisService {

    private static final Logger LOG = LoggerFactory.getLogger(ArtemisService.class);
    private final ArtemisConfigurationService artemisConfigurationService;

    public ArtemisService(ArtemisConfigurationService artemisConfigurationService) {
        this.artemisConfigurationService = artemisConfigurationService;
    }

    private ArtemisConfigurationDTO getArtemisConfiguration(Long id) {
        return artemisConfigurationService.findOne(id).orElse(null);
    }

    public String getAcsEventsResponse(
        Long configId,
        String pageNo,
        OffsetDateTime startTime,
        OffsetDateTime endTime,
        String[] doorIndexCodes
    ) throws Exception {
        ArtemisConfigurationDTO artemisConfiguration = getArtemisConfiguration(configId);
        if (artemisConfiguration != null) {
            Map<String, Object> paramMap = new HashMap<String, Object>();
            paramMap.put("pageNo", pageNo);
            paramMap.put("pageSize", artemisConfiguration.getPageSize());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");
            paramMap.put("startTime", startTime.format(formatter));
            paramMap.put("endTime", endTime.format(formatter));
            paramMap.put("sort", "eventTime");
            paramMap.put("order", "asc");
            paramMap.put("doorIndexCodes", doorIndexCodes);
            String body = JSON.toJSON(paramMap).toString();
            Map<String, String> pathMap = new HashMap<>(2);
            pathMap.put("https://", artemisConfiguration.getPath());
            ArtemisConfig artemisConfig = new ArtemisConfig(
                artemisConfiguration.getHost(),
                artemisConfiguration.getAppKey(),
                artemisConfiguration.getAppSecret()
            );
            return ArtemisHttpUtil.doPostStringArtemis(artemisConfig, pathMap, body, null, null, "application/json");
        } else {
            return "config is null";
        }
    }

    public String getAcsEvent(
        Long configId,
        String pageNo,
        OffsetDateTime startTime,
        OffsetDateTime endTime,
        String[] doorIndexCodes,
        String[] personIds
    ) throws Exception {
        ArtemisConfigurationDTO artemisConfiguration = getArtemisConfiguration(configId);
        if (artemisConfiguration != null) {
            Map<String, Object> paramMap = new HashMap<String, Object>();
            paramMap.put("pageNo", pageNo);
            paramMap.put("pageSize", artemisConfiguration.getPageSize());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");
            paramMap.put("startTime", startTime.format(formatter));
            paramMap.put("endTime", endTime.format(formatter));
            paramMap.put("sort", "eventTime");
            paramMap.put("order", "asc");
            paramMap.put("doorIndexCodes", doorIndexCodes);
            paramMap.put("personIds", personIds);
            String body = JSON.toJSON(paramMap).toString();
            Map<String, String> pathMap = new HashMap<>(2);
            pathMap.put("https://", artemisConfiguration.getPath());
            ArtemisConfig artemisConfig = new ArtemisConfig(
                artemisConfiguration.getHost(),
                artemisConfiguration.getAppKey(),
                artemisConfiguration.getAppSecret()
            );
            return ArtemisHttpUtil.doPostStringArtemis(artemisConfig, pathMap, body, null, null, "application/json");
        } else {
            return "config is null";
        }
    }

    public String updatePerson(Long configId, String orgIndexCode, String personId, String personName, String phoneNo, String hostName)
        throws Exception {
        ArtemisConfigurationDTO artemisConfiguration = getArtemisConfiguration(configId);
        if (artemisConfiguration != null) {
            Map<String, Object> paramMap = new HashMap<String, Object>();
            paramMap.put("personId", personId);
            paramMap.put("personName", personName);
            paramMap.put("phoneNo", phoneNo);
            paramMap.put("orgIndexCode", orgIndexCode);
            paramMap.put("jobNo", hostName);
            String body = JSON.toJSON(paramMap).toString();
            Map<String, String> pathMap = new HashMap<>(2);
            pathMap.put("https://", artemisConfiguration.getPath());
            ArtemisConfig artemisConfig = new ArtemisConfig(
                artemisConfiguration.getHost(),
                artemisConfiguration.getAppKey(),
                artemisConfiguration.getAppSecret()
            );
            return ArtemisHttpUtil.doPostStringArtemis(artemisConfig, pathMap, body, null, null, "application/json");
        } else {
            return "config is null";
        }
    }

    public String getOrg(Long configId, String[] orgIndexCodes) throws Exception {
        ArtemisConfigurationDTO artemisConfiguration = getArtemisConfiguration(configId);
        if (artemisConfiguration != null) {
            Map<String, Object> paramMap = new HashMap<String, Object>();
            paramMap.put("orgIndexCodes", orgIndexCodes);
            String body = JSON.toJSON(paramMap).toString();
            Map<String, String> pathMap = new HashMap<>(2);
            pathMap.put("https://", artemisConfiguration.getPath());
            ArtemisConfig artemisConfig = new ArtemisConfig(
                artemisConfiguration.getHost(),
                artemisConfiguration.getAppKey(),
                artemisConfiguration.getAppSecret()
            );
            return ArtemisHttpUtil.doPostStringArtemis(artemisConfig, pathMap, body, null, null, "application/json");
        } else {
            return "config is null";
        }
    }

    public String getPerson(Long configId, String[] orgIndexCodes) throws Exception {
        ArtemisConfigurationDTO artemisConfiguration = getArtemisConfiguration(configId);
        if (artemisConfiguration != null) {
            Map<String, Object> paramMap = new HashMap<String, Object>();
            paramMap.put("orgIndexCodes", String.join(",", orgIndexCodes));
            paramMap.put("pageNo", 1);
            paramMap.put("pageSize", 1000);
            String body = JSON.toJSON(paramMap).toString();
            Map<String, String> pathMap = new HashMap<>(2);
            pathMap.put("https://", artemisConfiguration.getPath());
            ArtemisConfig artemisConfig = new ArtemisConfig(
                artemisConfiguration.getHost(),
                artemisConfiguration.getAppKey(),
                artemisConfiguration.getAppSecret()
            );
            return ArtemisHttpUtil.doPostStringArtemis(artemisConfig, pathMap, body, null, null, "application/json");
        } else {
            return "config is null";
        }
    }

    public String getPersonBarCode(Long configId, String personId, Integer duration, Integer maxLock) throws Exception {
        ArtemisConfigurationDTO artemisConfiguration = getArtemisConfiguration(configId);
        if (artemisConfiguration != null) {
            Map<String, Object> paramMap = new HashMap<String, Object>();
            paramMap.put("personId", personId);
            paramMap.put("duration", duration);
            paramMap.put("maxLock", maxLock);
            String body = JSON.toJSON(paramMap).toString();
            Map<String, String> pathMap = new HashMap<>(2);
            pathMap.put("https://", artemisConfiguration.getPath());
            ArtemisConfig artemisConfig = new ArtemisConfig(
                artemisConfiguration.getHost(),
                artemisConfiguration.getAppKey(),
                artemisConfiguration.getAppSecret()
            );
            return ArtemisHttpUtil.doPostStringArtemis(artemisConfig, pathMap, body, null, null, "application/json");
        } else {
            return "config is null";
        }
    }

    public static void main(String[] args) {
        String host = "192.168.1.250";
        String appKey = "29577024";
        String appSecret = "a9gxRCvIa51QBD4WGD8c";

        ArtemisConfig artemisConfig = new ArtemisConfig(host, appKey, appSecret);
        String path = "/artemis/api/resource/v1/person/single/update";
        Map<String, Object> paramMap = new HashMap<String, Object>();
        paramMap.put("personId", "1948f46ae974474db8bc3f05a2482635");
        paramMap.put("personName", "李四");
        paramMap.put("phoneNo", "13883678760");
        paramMap.put("orgIndexCode", "b5e661cf6139485e856d579b7cec8c58");

        String body = JSON.toJSON(paramMap).toString();
        Map<String, String> pathMap = new HashMap<>(2);
        pathMap.put("https://", path);
        try {
            System.out.println(ArtemisHttpUtil.doPostStringArtemis(artemisConfig, pathMap, body, null, null, "application/json"));
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
