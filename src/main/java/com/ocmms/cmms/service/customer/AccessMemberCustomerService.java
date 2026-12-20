package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.service.AccessMemberQueryService;
import com.ocmms.cmms.service.AccessMemberService;
import com.ocmms.cmms.service.criteria.AccessMemberCriteria;
import com.ocmms.cmms.service.dto.AccessMemberDTO;
import com.ocmms.cmms.service.dto.DoorAccessEventDTO;
import java.time.ZonedDateTime;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.StringFilter;
import tech.jhipster.service.filter.ZonedDateTimeFilter;

@Service
public class AccessMemberCustomerService {

    private static final Logger LOG = LoggerFactory.getLogger(AccessMemberCustomerService.class);

    private final AccessMemberQueryService accessMemberQueryService;
    private final AccessMemberService accessMemberService;

    public AccessMemberCustomerService(AccessMemberQueryService accessMemberQueryService, AccessMemberService accessMemberService) {
        this.accessMemberQueryService = accessMemberQueryService;
        this.accessMemberService = accessMemberService;
    }

    public long getOrgOnSiteMemberCount(String orgIndexCode) {
        StringFilter orgIndexCodeFilter = new StringFilter();
        orgIndexCodeFilter.setEquals(orgIndexCode);

        //ZonedDateTime dateTime = ZonedDateTime.now().minusDays(1);
        //ZonedDateTimeFilter lastEventTimeFilter = new ZonedDateTimeFilter();
        //lastEventTimeFilter.setGreaterThanOrEqual(dateTime);

        StringFilter inAndOutTypeFilter = new StringFilter();
        inAndOutTypeFilter.setEquals("1");

        AccessMemberCriteria accessMemberCriteria = new AccessMemberCriteria();
        accessMemberCriteria.setOrgIndexCode(orgIndexCodeFilter);
        //accessMemberCriteria.setLastEventTime(lastEventTimeFilter);
        accessMemberCriteria.setInAndOutType(inAndOutTypeFilter);
        long count = accessMemberQueryService.countByCriteria(accessMemberCriteria);
        LOG.info("Org on-site member count for orgIndexCode {}: {}", orgIndexCode, count);
        return count;
        // return accessMemberQueryService.countByCriteria(accessMemberCriteria);
    }

    public AccessMemberDTO updateAccessMemberStatus(DoorAccessEventDTO doorAccessEvent) {
        StringFilter personIdFilter = new StringFilter();
        personIdFilter.setEquals(doorAccessEvent.getPersonId());
        AccessMemberCriteria accessMemberCriteria = new AccessMemberCriteria();
        accessMemberCriteria.setPersonId(personIdFilter);
        //Sort sort = Sort.by(Direction.DESC, "eventTime");

        Pageable page = PageRequest.of(0, 1);
        List<AccessMemberDTO> accessMemberDTOS = accessMemberQueryService.findByCriteria(accessMemberCriteria, page).getContent();
        if (!accessMemberDTOS.isEmpty()) {
            AccessMemberDTO accessMemberDTO = accessMemberDTOS.getFirst();
            accessMemberDTO.setInAndOutType(doorAccessEvent.getInAndOutType());
            accessMemberDTO.setOrgName(doorAccessEvent.getOrgName());
            accessMemberDTO.setOrgIndexCode(doorAccessEvent.getOrgIndexCode());
            return accessMemberService.update(accessMemberDTO);
        } else {
            AccessMemberDTO accessMemberDTO = new AccessMemberDTO();
            accessMemberDTO.setInAndOutType(doorAccessEvent.getInAndOutType());
            accessMemberDTO.setOrgName(doorAccessEvent.getOrgName());
            accessMemberDTO.setOrgIndexCode(doorAccessEvent.getOrgIndexCode());
            accessMemberDTO.setPersonId(doorAccessEvent.getPersonId());
            accessMemberDTO.setPersonName(doorAccessEvent.getPersonName());
            return accessMemberService.save(accessMemberDTO);
        }
    }
}
