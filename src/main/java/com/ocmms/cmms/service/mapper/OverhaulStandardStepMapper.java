package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OverhaulStandard;
import com.ocmms.cmms.domain.OverhaulStandardStep;
import com.ocmms.cmms.service.dto.OverhaulStandardDTO;
import com.ocmms.cmms.service.dto.OverhaulStandardStepDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OverhaulStandardStep} and its DTO {@link OverhaulStandardStepDTO}.
 */
@Mapper(componentModel = "spring")
public interface OverhaulStandardStepMapper extends EntityMapper<OverhaulStandardStepDTO, OverhaulStandardStep> {
    @Mapping(target = "standard", source = "standard", qualifiedByName = "overhaulStandardStandardCode")
    OverhaulStandardStepDTO toDto(OverhaulStandardStep s);

    @Named("overhaulStandardStandardCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "standardCode", source = "standardCode")
    OverhaulStandardDTO toDtoOverhaulStandardStandardCode(OverhaulStandard overhaulStandard);
}
