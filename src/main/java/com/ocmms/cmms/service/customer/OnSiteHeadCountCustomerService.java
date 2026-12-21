package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.domain.enumeration.PersonType;
import com.ocmms.cmms.service.OnSiteHeadCountQueryService;
import com.ocmms.cmms.service.OnSiteHeadCountService;
import com.ocmms.cmms.service.criteria.OnSiteHeadCountCriteria;
import com.ocmms.cmms.service.criteria.OnSiteHeadCountCriteria.PersonTypeFilter;
import com.ocmms.cmms.service.dto.AccessMemberDTO;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.OnSiteHeadCountDTO;
import com.ocmms.cmms.web.rest.customer.SubTopicData;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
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
        PersonTypeFilter personTypeFilter = new PersonTypeFilter();
        personTypeFilter.setEquals(PersonType.FTE);
        onSiteHeadCountCriteria.setPersonType(personTypeFilter);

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
            if ("1".equals(accessMemberDTO.getInAndOutType())) {
                onSiteHeadCountDTO.setOrgCount(1);
            } else {
                onSiteHeadCountDTO.setOrgCount(0);
            }
            onSiteHeadCountDTO.setOrgName(accessMemberDTO.getOrgName());
            onSiteHeadCountDTO.setOrgIndexCode(accessMemberDTO.getOrgIndexCode());
            onSiteHeadCountDTO.setPersonType(PersonType.FTE);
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

        OnSiteHeadcountVo onSiteHeadcountVo = getOnSiteHeadcountVo();
        List<OnSiteHeadcountVo> children = onSiteHeadcountVo.getChildren();
        for (OnSiteHeadcountVo child : children) {
            subTopicData.getCategory().add(child.getGroupName().replace("_", " "));
            subTopicData.getValues().add(BigDecimal.valueOf(child.getFte()));
        }
        subTopicData.getCategory().add("CONTRACTOR");
        subTopicData.getValues().add(onSiteHeadcountVo.getContractor());

        subTopicData.getCategory().add("VISITOR");
        subTopicData.getValues().add(onSiteHeadcountVo.getVisitor());

        return subTopicData;
    }

    public Map<String, Map<String, Map<String, Integer>>> getGroupOrgPersonTypeCount() {
        OnSiteHeadCountCriteria onSiteHeadCountCriteria = new OnSiteHeadCountCriteria();

        Sort sort = Sort.by(Direction.DESC, "orgGroupName", "orgName", "personType");

        Pageable pageable = PageRequest.of(0, 1000, sort);
        List<OnSiteHeadCountDTO> list = new ArrayList<>();
        Page<OnSiteHeadCountDTO> result;
        do {
            result = onSiteHeadCountQueryService.findByCriteria(onSiteHeadCountCriteria, pageable);
            list.addAll(result.getContent());
            pageable = result.nextPageable();
        } while (result.hasNext());

        if (list.isEmpty()) {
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
                            e -> e.getPersonType() == null ? "" : e.getPersonType().name(),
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

    public OnSiteHeadcountVo getOnSiteHeadcountVo() {
        Map<String, Map<String, Map<String, Integer>>> groupOrgPersonTypeCount = getGroupOrgPersonTypeCount();
        OnSiteHeadcountVo root = new OnSiteHeadcountVo();
        root.setGroupName("Root");
        root.setTotal(0);
        root.setFte(0);
        root.setContractor(0);
        root.setVisitor(0);

        for (Map.Entry<String, Map<String, Map<String, Integer>>> groupEntry : groupOrgPersonTypeCount.entrySet()) {
            OnSiteHeadcountVo groupVo = new OnSiteHeadcountVo();
            groupVo.setGroupName(groupEntry.getKey());
            groupVo.setTotal(0);
            groupVo.setFte(0);
            groupVo.setContractor(0);
            groupVo.setVisitor(0);

            for (Map.Entry<String, Map<String, Integer>> orgEntry : groupEntry.getValue().entrySet()) {
                Map<String, Integer> personTypeCounts = orgEntry.getValue();
                OnSiteHeadcountVo orgVo = new OnSiteHeadcountVo();
                orgVo.setGroupName(orgEntry.getKey());
                orgVo.setFte(personTypeCounts.getOrDefault("FTE", 0));
                orgVo.setContractor(personTypeCounts.getOrDefault("CONTRACTOR", 0));
                orgVo.setVisitor(personTypeCounts.getOrDefault("VISITOR", 0));
                orgVo.setTotal(personTypeCounts.values().stream().mapToInt(Integer::intValue).sum());
                groupVo.getChildren().add(orgVo);

                groupVo.setTotal(groupVo.getTotal() + orgVo.getTotal());
                groupVo.setFte(groupVo.getFte() + orgVo.getFte());
                groupVo.setContractor(groupVo.getContractor() + orgVo.getContractor());
                groupVo.setVisitor(groupVo.getVisitor() + orgVo.getVisitor());
            }

            root.getChildren().add(groupVo);
            root.setTotal(root.getTotal() + groupVo.getTotal());
            root.setFte(root.getFte() + groupVo.getFte());
            root.setContractor(root.getContractor() + groupVo.getContractor());
            root.setVisitor(root.getVisitor() + groupVo.getVisitor());
        }
        return root;
    }
}
