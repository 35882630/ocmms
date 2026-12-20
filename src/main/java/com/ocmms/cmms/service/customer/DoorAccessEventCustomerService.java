package com.ocmms.cmms.service.customer;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.ocmms.cmms.domain.enumeration.DoorFunctionType;
import com.ocmms.cmms.service.AccessControlDoorQueryService;
import com.ocmms.cmms.service.AccessMemberQueryService;
import com.ocmms.cmms.service.DoorAccessEventQueryService;
import com.ocmms.cmms.service.DoorAccessEventService;
import com.ocmms.cmms.service.criteria.AccessControlDoorCriteria;
import com.ocmms.cmms.service.criteria.AccessControlDoorCriteria.DoorFunctionTypeFilter;
import com.ocmms.cmms.service.criteria.AccessMemberCriteria;
import com.ocmms.cmms.service.criteria.DoorAccessEventCriteria;
import com.ocmms.cmms.service.dto.AccessControlDoorDTO;
import com.ocmms.cmms.service.dto.AccessMemberDTO;
import com.ocmms.cmms.service.dto.DoorAccessEventDTO;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.StringFilter;

@Service
public class DoorAccessEventCustomerService {

    private static final Logger LOG = LoggerFactory.getLogger(DoorAccessEventCustomerService.class);

    private final DoorAccessEventQueryService doorAccessEventQueryService;
    private final AccessControlDoorQueryService accessControlDoorQueryService;
    private final DoorAccessEventService doorAccessEventService;
    private final AccessMemberQueryService accessMemberQueryService;
    private final ArtemisService artemisService;
    private final AccessMemberCustomerService accessMemberCustomerService;
    private final OnSiteHeadCountCustomerService onSiteHeadCountCustomerService;

    public DoorAccessEventCustomerService(
        AccessMemberCustomerService accessMemberCustomerService,
        AccessMemberQueryService accessMemberQueryService,
        DoorAccessEventService doorAccessEventService,
        DoorAccessEventQueryService doorAccessEventQueryService,
        AccessControlDoorQueryService accessControlDoorQueryService,
        ArtemisService artemisService,
        OnSiteHeadCountCustomerService onSiteHeadCountCustomerService
    ) {
        this.accessMemberQueryService = accessMemberQueryService;
        this.doorAccessEventService = doorAccessEventService;
        this.doorAccessEventQueryService = doorAccessEventQueryService;
        this.accessControlDoorQueryService = accessControlDoorQueryService;
        this.artemisService = artemisService;
        this.accessMemberCustomerService = accessMemberCustomerService;
        this.onSiteHeadCountCustomerService = onSiteHeadCountCustomerService;
    }

    public String[] getDoorIndexCodesByFunctionType(DoorFunctionType doorFunctionType) {
        AccessControlDoorCriteria accessControlDoorCriteria = new AccessControlDoorCriteria();
        DoorFunctionTypeFilter doorFunctionTypeFilter = new DoorFunctionTypeFilter();
        doorFunctionTypeFilter.setEquals(doorFunctionType);
        accessControlDoorCriteria.setFunctionType(doorFunctionTypeFilter);

        //Sort sort=Sort.by(Direction.ASC, "dataRecordTime");
        Pageable page = PageRequest.of(0, 1000);
        Page<AccessControlDoorDTO> accessControlDoorPage = accessControlDoorQueryService.findByCriteria(accessControlDoorCriteria, page);
        List<AccessControlDoorDTO> accessControlDoorDTOS = accessControlDoorPage.getContent();
        return accessControlDoorDTOS
            .stream()
            .map(AccessControlDoorDTO::getDoorIndexCode)
            .toArray(String[]::new);
    }

    public String[] getPersonIdsByPersonNames(List<String> personNames) {
        AccessMemberCriteria accessMemberCriteria = new AccessMemberCriteria();

        StringFilter personNameFilter = new StringFilter();
        personNameFilter.setIn(personNames);
        accessMemberCriteria.setOrgName(personNameFilter);

        //Sort sort=Sort.by(Direction.ASC, "dataRecordTime");
        Pageable page = PageRequest.of(0, 1000);
        Page<AccessMemberDTO> accessMemberPage = accessMemberQueryService.findByCriteria(accessMemberCriteria, page);
        List<AccessMemberDTO> accessMemberDTOS = accessMemberPage.getContent();
        return accessMemberDTOS
            .stream()
            .map(AccessMemberDTO::getPersonId)
            .toArray(String[]::new);
    }

    public void saveDoorAccessEvent(DoorAccessEventDTO doorAccessEvent) {
        StringFilter eventIdFilter = new StringFilter();
        eventIdFilter.setEquals(doorAccessEvent.getEventId());
        DoorAccessEventCriteria doorAccessEventCriteria = new DoorAccessEventCriteria();
        doorAccessEventCriteria.setEventId(eventIdFilter);
        long count = doorAccessEventQueryService.countByCriteria(doorAccessEventCriteria);
        if (count > 0) {
            return;
        }
        onSiteHeadCountCustomerService.updateOnSiteHeadCount(
            accessMemberCustomerService.updateAccessMemberStatus(doorAccessEventService.save(doorAccessEvent))
        );
    }

    public List<DoorAccessEventDTO> getDoorAccessEvents(OffsetDateTime startTime, OffsetDateTime endTime, String[] doorIndexCodes) {
        List<DoorAccessEventDTO> doorAccessControlEvents = new ArrayList<>();
        int totalPage = 1;
        int page = 1;
        while (page < totalPage + 1) {
            String result = null;
            try {
                result = artemisService.getAcsEventsResponse(1500L, String.valueOf(page), startTime, endTime, doorIndexCodes);
            } catch (Exception e) {
                LOG.error(e.getMessage());
                return null;
            }
            JSONObject json = JSON.parseObject(result);
            String message = json.getString("msg");
            if (message != null && message.equals("success")) {
                totalPage = json.getJSONObject("data").getIntValue("totalPage");
                page = json.getJSONObject("data").getIntValue("pageNo");
                doorAccessControlEvents.addAll(
                    json.getJSONObject("data").getObject("list", new TypeReference<ArrayList<DoorAccessEventDTO>>() {})
                );
                page = page + 1;
            }
        }
        return doorAccessControlEvents;
    }

    public void doorAccessEventHandler(OffsetDateTime startTime, OffsetDateTime endTime) throws Exception {
        //获取最近门禁访问记录
        List<DoorAccessEventDTO> doorAccessEvents = getDoorAccessEvents(
            startTime,
            endTime,
            getDoorIndexCodesByFunctionType(DoorFunctionType.GUARD_GATE)
        );
        if (doorAccessEvents != null) {
            for (DoorAccessEventDTO doorAccessEvent : doorAccessEvents) {
                //去除无效记录
                if (doorAccessEvent.getOrgIndexCode() != null && !Objects.equals(doorAccessEvent.getPersonId(), "")) {
                    saveDoorAccessEvent(doorAccessEvent);
                }
            }
        } else {
            LOG.info("get doorAccessEvents is null");
        }
    }

    //@Scheduled(cron = "0/5 * * * * ?")
    //@Scheduled(cron="0 0/1 * * * *")
    //@Scheduled(cron = "0 9 17 31 5 ?")
    //@Scheduled(cron = "0 0 5-20 * * ? *")
    public void doorAccessControlEvents() throws Exception {
        OffsetDateTime endTime = OffsetDateTime.now();
        OffsetDateTime startTime = endTime.minusSeconds(120);
        doorAccessEventHandler(startTime, endTime);
        LOG.info("start...");
        //doorAccessEventUpdateHandler();
    }

    public List<DoorAccessEventDTO> getEvent(OffsetDateTime startTime, OffsetDateTime endTime, List<String> members) {
        List<DoorAccessEventDTO> doorAccessControlEvents = new ArrayList<>();
        int totalPage = 1;
        int page = 1;
        while (page < totalPage + 1) {
            String result = null;
            try {
                result = artemisService.getAcsEvent(
                    1500L,
                    String.valueOf(page),
                    startTime,
                    endTime,
                    this.getDoorIndexCodesByFunctionType(DoorFunctionType.GUARD_GATE),
                    this.getPersonIdsByPersonNames(members)
                );
            } catch (Exception e) {
                LOG.error(e.getMessage());
                return null;
            }
            JSONObject json = JSON.parseObject(result);
            String message = json.getString("msg");
            if (message != null && message.equals("success")) {
                totalPage = json.getJSONObject("data").getIntValue("totalPage");
                page = json.getJSONObject("data").getIntValue("pageNo");
                doorAccessControlEvents.addAll(
                    json.getJSONObject("data").getObject("list", new TypeReference<ArrayList<DoorAccessEventDTO>>() {})
                );
                page = page + 1;
            }
        }
        return doorAccessControlEvents;
    }

    private final String[] doorIndexCodes = new String[] {
        "2a0740f130e745bc9634c82bb87dd7ae",
        "30809fa0de5b45e8a68df242909fd51e",
        "879258fdea86473face10538789d9df2",
        "a0110ce7b21944089903b36c68880c0b",
        "aa32146f8f004c199e5b6a793b8ee39b",
        "c5bae09894644a53b9b765da3e50a551",
    };

    private final String[] personIds = new String[] {
        "6ddddb74003940a881ac9882a7df49e2",
        "973810d803104211938552f632065ce0",
        "b9377edecf304eeaa99b5dfbc2e3b79b",
        "77a1b08e498e4d78b00772ea694d26c4",
        "9ddc07930f864ce0a2a0c431d1528dbb",
    };

    public List<DoorAccessEventDTO> getEvents(OffsetDateTime startTime, OffsetDateTime endTime) {
        List<DoorAccessEventDTO> doorAccessControlEvents = new ArrayList<>();
        int totalPage = 1;
        int page = 1;
        while (page < totalPage + 1) {
            String result = null;
            try {
                result = artemisService.getAcsEvent(1500L, String.valueOf(page), startTime, endTime, doorIndexCodes, personIds);
            } catch (Exception e) {
                LOG.error(e.getMessage());
                return null;
            }
            JSONObject json = JSON.parseObject(result);
            String message = json.getString("msg");
            if (message != null && message.equals("success")) {
                totalPage = json.getJSONObject("data").getIntValue("totalPage");
                page = json.getJSONObject("data").getIntValue("pageNo");
                doorAccessControlEvents.addAll(
                    json.getJSONObject("data").getObject("list", new TypeReference<ArrayList<DoorAccessEventDTO>>() {})
                );
                page = page + 1;
            }
        }
        return doorAccessControlEvents;
    }
}
