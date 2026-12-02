package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.ReportDefine;
import com.ocmms.cmms.domain.ReportTemplate;
import com.ocmms.cmms.service.dto.ReportDefineDTO;
import com.ocmms.cmms.service.dto.ReportTemplateDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ReportDefine} and its DTO {@link ReportDefineDTO}.
 */
@Mapper(componentModel = "spring")
public interface ReportDefineMapper extends EntityMapper<ReportDefineDTO, ReportDefine> {
    @Mapping(target = "reportTemplates", source = "reportTemplates", qualifiedByName = "reportTemplateIdSet")
    ReportDefineDTO toDto(ReportDefine s);

    @Mapping(target = "reportTemplates", ignore = true)
    @Mapping(target = "removeReportTemplate", ignore = true)
    ReportDefine toEntity(ReportDefineDTO reportDefineDTO);

    @Named("reportTemplateId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ReportTemplateDTO toDtoReportTemplateId(ReportTemplate reportTemplate);

    @Named("reportTemplateIdSet")
    default Set<ReportTemplateDTO> toDtoReportTemplateIdSet(Set<ReportTemplate> reportTemplate) {
        return reportTemplate.stream().map(this::toDtoReportTemplateId).collect(Collectors.toSet());
    }
}
