package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MailTemplate;
import com.ocmms.cmms.domain.ReportTemplate;
import com.ocmms.cmms.service.dto.MailTemplateDTO;
import com.ocmms.cmms.service.dto.ReportTemplateDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MailTemplate} and its DTO {@link MailTemplateDTO}.
 */
@Mapper(componentModel = "spring")
public interface MailTemplateMapper extends EntityMapper<MailTemplateDTO, MailTemplate> {
    @Mapping(target = "reportTemplates", source = "reportTemplates", qualifiedByName = "reportTemplateIdSet")
    MailTemplateDTO toDto(MailTemplate s);

    @Mapping(target = "reportTemplates", ignore = true)
    @Mapping(target = "removeReportTemplate", ignore = true)
    MailTemplate toEntity(MailTemplateDTO mailTemplateDTO);

    @Named("reportTemplateId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ReportTemplateDTO toDtoReportTemplateId(ReportTemplate reportTemplate);

    @Named("reportTemplateIdSet")
    default Set<ReportTemplateDTO> toDtoReportTemplateIdSet(Set<ReportTemplate> reportTemplate) {
        return reportTemplate.stream().map(this::toDtoReportTemplateId).collect(Collectors.toSet());
    }
}
