package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.service.OnSiteHeadCountQueryService;
import com.ocmms.cmms.service.OnSiteHeadCountService;
import com.ocmms.cmms.service.criteria.OnSiteHeadCountCriteria;
import com.ocmms.cmms.service.dto.AccessMemberDTO;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.OnSiteHeadCountDTO;
import com.ocmms.cmms.web.rest.customer.SubTopicData;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.StringFilter;

@Service
public class OnSiteHeadCountCustomerService implements SubTopicDataService {

    private static final Logger LOG = LoggerFactory.getLogger(OnSiteHeadCountCustomerService.class);
    private final OnSiteHeadCountQueryService onSiteHeadCountQueryService;
    private final OnSiteHeadCountService onSiteHeadCountService;
    private final AccessMemberCustomerService accessMemberCustomerService;

    public OnSiteHeadCountCustomerService(
        OnSiteHeadCountQueryService onSiteHeadCountQueryService,
        OnSiteHeadCountService onSiteHeadCountService,
        AccessMemberCustomerService accessMemberCustomerService
    ) {
        this.onSiteHeadCountQueryService = onSiteHeadCountQueryService;
        this.onSiteHeadCountService = onSiteHeadCountService;
        this.accessMemberCustomerService = accessMemberCustomerService;
    }

    public OnSiteHeadCountDTO updateOnSiteHeadCount(AccessMemberDTO accessMemberDTO) {
        StringFilter orgIndexCodeFilter = new StringFilter();
        orgIndexCodeFilter.setEquals(accessMemberDTO.getOrgIndexCode());
        LOG.info("Updating on-site head count for orgIndexCode: {}", accessMemberDTO.getOrgIndexCode());
        OnSiteHeadCountCriteria onSiteHeadCountCriteria = new OnSiteHeadCountCriteria();
        onSiteHeadCountCriteria.setOrgIndexCode(orgIndexCodeFilter);

        Pageable page = PageRequest.of(0, 1);
        List<OnSiteHeadCountDTO> onSiteHeadCountDTOS = onSiteHeadCountQueryService
            .findByCriteria(onSiteHeadCountCriteria, page)
            .getContent();
        if (!onSiteHeadCountDTOS.isEmpty()) {
            OnSiteHeadCountDTO onSiteHeadCountDTO = onSiteHeadCountDTOS.getFirst();
            onSiteHeadCountDTO.setOrgCount((int) accessMemberCustomerService.getOrgOnSiteMemberCount(accessMemberDTO.getOrgIndexCode()));
            LOG.info(
                "Updated on-site head count for orgIndexCode: {} count {}",
                accessMemberDTO.getOrgIndexCode(),
                onSiteHeadCountDTO.getOrgCount()
            );
            return onSiteHeadCountService.update(onSiteHeadCountDTO);
        } else {
            OnSiteHeadCountDTO onSiteHeadCountDTO = new OnSiteHeadCountDTO();
            if (accessMemberDTO.getInAndOutType().equals("1")) {
                onSiteHeadCountDTO.setOrgCount(1);
            } else {
                onSiteHeadCountDTO.setOrgCount(0);
            }
            onSiteHeadCountDTO.setOrgName(accessMemberDTO.getOrgName());
            onSiteHeadCountDTO.setOrgIndexCode(accessMemberDTO.getOrgIndexCode());
            LOG.info(
                "Updated new member on-site head count for orgIndexCode: {} count {}",
                accessMemberDTO.getOrgIndexCode(),
                onSiteHeadCountDTO.getOrgCount()
            );
            return onSiteHeadCountService.save(onSiteHeadCountDTO);
        }
    }

    @Override
    public SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData subTopicData = new SubTopicData();
        OnSiteHeadCountCriteria onSiteHeadCountCriteria = new OnSiteHeadCountCriteria();

        Sort sort = Sort.by(Direction.DESC, "orgGroupName");

        Pageable page = PageRequest.of(0, 1000, sort);
        List<OnSiteHeadCountDTO> onSiteHeadCountDTOS = onSiteHeadCountQueryService
            .findByCriteria(onSiteHeadCountCriteria, page)
            .getContent();

        Map<String, Integer> sumByOrgGroupName = onSiteHeadCountDTOS
            .stream()
            .collect(
                Collectors.groupingBy(
                    OnSiteHeadCountDTO::getOrgGroupName,
                    Collectors.reducing(0, OnSiteHeadCountDTO::getOrgCount, Integer::sum)
                )
            );
        for (String orgGroupName : sumByOrgGroupName.keySet()) {
            subTopicData.getCategory().add(orgGroupName);
            subTopicData.getValues().add(BigDecimal.valueOf(sumByOrgGroupName.get(orgGroupName)));
        }
        return subTopicData;
    }

    public Map<String, Map<String, Map<String, Integer>>> getGroupOrgPersonTypeCount() {
        OnSiteHeadCountCriteria onSiteHeadCountCriteria = new OnSiteHeadCountCriteria();

        Sort sort = Sort.by(Direction.DESC, "orgGroupName", "orgName", "personType");

        Pageable page = PageRequest.of(0, 1000, sort);
        List<OnSiteHeadCountDTO> list = onSiteHeadCountQueryService.findByCriteria(onSiteHeadCountCriteria, page).getContent();
        if (list == null || list.isEmpty()) {
            return Collections.emptyMap();
        }

        return list
            .stream()
            .collect(
                Collectors.groupingBy(
                    e -> safe(e.getOrgGroupName()),
                    LinkedHashMap::new,
                    Collectors.groupingBy(
                        e -> safe(e.getOrgName()),
                        LinkedHashMap::new,
                        Collectors.groupingBy(
                            e -> safe(e.getPersonType().name()),
                            LinkedHashMap::new,
                            Collectors.summingInt(e -> e.getOrgCount() == null ? 0 : e.getOrgCount())
                        )
                    )
                )
            );
    }

    private String safe(String s) {
        return s == null ? "" : s;
    }
}
