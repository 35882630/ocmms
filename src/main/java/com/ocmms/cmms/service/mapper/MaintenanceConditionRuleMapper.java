package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaintenanceConditionRule;
import com.ocmms.cmms.domain.MaintenanceStandard;
import com.ocmms.cmms.domain.OtTagConfiguration;
import com.ocmms.cmms.service.dto.MaintenanceConditionRuleDTO;
import com.ocmms.cmms.service.dto.MaintenanceStandardDTO;
import com.ocmms.cmms.service.dto.OtTagConfigurationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaintenanceConditionRule} and its DTO {@link MaintenanceConditionRuleDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaintenanceConditionRuleMapper extends EntityMapper<MaintenanceConditionRuleDTO, MaintenanceConditionRule> {
    @Mapping(target = "standard", source = "standard", qualifiedByName = "maintenanceStandardStandardCode")
    @Mapping(target = "otTagConfiguration", source = "otTagConfiguration", qualifiedByName = "otTagConfigurationTagName")
    MaintenanceConditionRuleDTO toDto(MaintenanceConditionRule s);

    @Named("maintenanceStandardStandardCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "standardCode", source = "standardCode")
    MaintenanceStandardDTO toDtoMaintenanceStandardStandardCode(MaintenanceStandard maintenanceStandard);

    @Named("otTagConfigurationTagName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tagName", source = "tagName")
    OtTagConfigurationDTO toDtoOtTagConfigurationTagName(OtTagConfiguration otTagConfiguration);
}
