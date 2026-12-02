package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.DashboardSubTopic;
import com.ocmms.cmms.domain.DashboardTopic;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.OtTagConfiguration;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.DashboardTopicDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.OtTagConfigurationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DashboardSubTopic} and its DTO {@link DashboardSubTopicDTO}.
 */
@Mapper(componentModel = "spring")
public interface DashboardSubTopicMapper extends EntityMapper<DashboardSubTopicDTO, DashboardSubTopic> {
    @Mapping(target = "dashboardTopic", source = "dashboardTopic", qualifiedByName = "dashboardTopicTopic")
    @Mapping(target = "owner", source = "owner", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "otTagName", source = "otTagName", qualifiedByName = "otTagConfigurationTagName")
    DashboardSubTopicDTO toDto(DashboardSubTopic s);

    @Named("dashboardTopicTopic")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "topic", source = "topic")
    DashboardTopicDTO toDtoDashboardTopicTopic(DashboardTopic dashboardTopic);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("otTagConfigurationTagName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tagName", source = "tagName")
    OtTagConfigurationDTO toDtoOtTagConfigurationTagName(OtTagConfiguration otTagConfiguration);
}
