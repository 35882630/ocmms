package com.ocmms.cmms.service.customer;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.ocmms.cmms.service.AccessMemberQueryService;
import com.ocmms.cmms.service.ArtemisConfigurationQueryService;
import com.ocmms.cmms.service.VisitorRegistrationService;
import com.ocmms.cmms.service.criteria.AccessMemberCriteria;
import com.ocmms.cmms.service.criteria.ArtemisConfigurationCriteria;
import com.ocmms.cmms.service.dto.AccessMemberDTO;
import com.ocmms.cmms.service.dto.ArtemisConfigurationDTO;
import com.ocmms.cmms.service.dto.VisitorRegistrationDTO;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.StringFilter;

@Service
public class VisitorRegistrationCustomerService {

    private static final int PAGE_SIZE = 1000;

    private final AccessMemberQueryService accessMemberQueryService;
    private final ArtemisConfigurationQueryService artemisConfigurationQueryService;
    private final ArtemisService artemisService;
    private final VisitorRegistrationService visitorRegistrationService;

    public VisitorRegistrationCustomerService(
        AccessMemberQueryService accessMemberQueryService,
        ArtemisConfigurationQueryService artemisConfigurationQueryService,
        ArtemisService artemisService,
        VisitorRegistrationService visitorRegistrationService
    ) {
        this.accessMemberQueryService = accessMemberQueryService;
        this.artemisConfigurationQueryService = artemisConfigurationQueryService;
        this.artemisService = artemisService;
        this.visitorRegistrationService = visitorRegistrationService;
    }

    public RegistrationOptions getOptions() {
        Map<String, HostOption> hosts = new LinkedHashMap<>();
        Map<String, VisitorCardOption> cards = new LinkedHashMap<>();
        for (AccessMemberDTO item : getAllAccessMembers()) {
            if (Boolean.TRUE.equals(item.getIsHost())) {
                if (item.getId() != null && StringUtils.hasText(item.getPersonName()) && StringUtils.hasText(item.getOrgIndexCode())) {
                    String hostKey = item.getPersonId() + "|" + item.getOrgIndexCode();
                    hosts.putIfAbsent(
                        hostKey,
                        new HostOption(item.getId(), item.getPersonName(), item.getOrgIndexCode(), item.getOrgName())
                    );
                }
            } else if (StringUtils.hasText(item.getPersonId())) {
                cards.putIfAbsent(item.getPersonId(), new VisitorCardOption(item.getPersonId(), item.getPersonName()));
            }
        }

        return new RegistrationOptions(new ArrayList<>(hosts.values()), new ArrayList<>(cards.values()));
    }

    public JSONObject register(RegistrationRequest request) throws Exception {
        if (
            !StringUtils.hasText(request.orgIndexCode()) ||
            !StringUtils.hasText(request.personId()) ||
            !StringUtils.hasText(request.personName()) ||
            !StringUtils.hasText(request.phoneNo()) ||
            !StringUtils.hasText(request.hostName())
        ) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "访客信息不完整");
        }

        AccessMemberDTO visitorCard = findAccessMember(request.personId(), null, null, null);
        AccessMemberDTO host = findAccessMember(null, request.orgIndexCode(), request.hostName(), true);
        JSONObject response = parseArtemisResponse(
            artemisService.updatePerson(
                getEnabledConfigurationId(),
                request.orgIndexCode(),
                request.personId(),
                request.personName(),
                request.phoneNo(),
                request.hostName()
            )
        );
        VisitorRegistrationDTO registration = new VisitorRegistrationDTO();
        registration.setVisitorName(request.personName());
        registration.setVisitorPhone(request.phoneNo());
        registration.setBaggeNumber(visitorCard);
        registration.setHost(host);
        VisitorRegistrationDTO savedRegistration = visitorRegistrationService.save(registration);
        response.put("registrationId", savedRegistration.getId());
        return response;
    }

    private List<AccessMemberDTO> getAllAccessMembers() {
        AccessMemberCriteria criteria = new AccessMemberCriteria();
        List<AccessMemberDTO> result = new ArrayList<>();
        Page<AccessMemberDTO> page;
        int pageNumber = 0;
        do {
            Pageable pageable = PageRequest.of(pageNumber++, PAGE_SIZE, Sort.by(Sort.Direction.ASC, "personName"));
            page = accessMemberQueryService.findByCriteria(criteria, pageable);
            result.addAll(page.getContent());
        } while (page.hasNext());
        return result;
    }

    private AccessMemberDTO findAccessMember(String personId, String orgIndexCode, String personName, Boolean isHost) {
        AccessMemberCriteria criteria = new AccessMemberCriteria();
        StringFilter personIdFilter = new StringFilter();
        if (personId != null) {
            personIdFilter.setEquals(personId);
            criteria.setPersonId(personIdFilter);
        }
        StringFilter orgIndexCodeFilter = new StringFilter();
        if (orgIndexCode != null) {
            orgIndexCodeFilter.setEquals(orgIndexCode);
            criteria.setOrgIndexCode(orgIndexCodeFilter);
        }
        StringFilter personNameFilter = new StringFilter();
        if (personName != null) {
            personNameFilter.setEquals(personName);
            criteria.setPersonName(personNameFilter);
        }
        if (isHost != null) {
            BooleanFilter hostFilter = new BooleanFilter();
            hostFilter.setEquals(isHost);
            criteria.setIsHost(hostFilter);
        }

        Page<AccessMemberDTO> result = accessMemberQueryService.findByCriteria(criteria, PageRequest.of(0, PAGE_SIZE));
        List<AccessMemberDTO> matches = result
            .getContent()
            .stream()
            .filter(member -> isHost != null ? Boolean.TRUE.equals(member.getIsHost()) : !Boolean.TRUE.equals(member.getIsHost()))
            .toList();
        if (matches.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, Boolean.TRUE.equals(isHost) ? "被拜访者不存在" : "访客卡不存在");
        }
        if (matches.size() != 1) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, Boolean.TRUE.equals(isHost) ? "被拜访者信息不唯一" : "访客卡信息不唯一");
        }
        return matches.getFirst();
    }

    private Long getEnabledConfigurationId() {
        ArtemisConfigurationCriteria criteria = new ArtemisConfigurationCriteria();
        BooleanFilter enabled = new BooleanFilter();
        enabled.setEquals(true);
        criteria.setEnabled(enabled);
        Page<ArtemisConfigurationDTO> configurations = artemisConfigurationQueryService.findByCriteria(criteria, PageRequest.of(0, 2));
        if (configurations.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "未配置启用的 Artemis 服务");
        }
        if (configurations.getTotalElements() != 1) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "请确保仅启用一个 Artemis 配置");
        }
        return configurations.getContent().getFirst().getId();
    }

    private JSONObject parseArtemisResponse(String rawResponse) {
        JSONObject response;
        try {
            response = JSON.parseObject(rawResponse);
        } catch (RuntimeException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Artemis 返回了无效响应", exception);
        }
        if (response == null || !isSuccessful(response)) {
            String message = response == null ? null : response.getString("msg");
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, StringUtils.hasText(message) ? message : "Artemis 请求失败");
        }
        return response;
    }

    private boolean isSuccessful(JSONObject response) {
        return "success".equalsIgnoreCase(response.getString("msg")) || "0".equals(response.getString("code"));
    }

    public record VisitorCardOption(String personId, String personName) {}

    public record HostOption(Long id, String personName, String orgIndexCode, String orgName) {}

    public record RegistrationOptions(List<HostOption> hosts, List<VisitorCardOption> cards) {}

    public record RegistrationRequest(
        @NotBlank String orgIndexCode,
        @NotBlank String personId,
        @NotBlank String personName,
        @NotBlank String phoneNo,
        @NotBlank String hostName
    ) {}
}
