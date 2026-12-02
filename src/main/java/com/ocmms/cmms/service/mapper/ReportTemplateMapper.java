package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MailTemplate;
import com.ocmms.cmms.domain.ReportDefine;
import com.ocmms.cmms.domain.ReportTemplate;
import com.ocmms.cmms.service.dto.MailTemplateDTO;
import com.ocmms.cmms.service.dto.ReportDefineDTO;
import com.ocmms.cmms.service.dto.ReportTemplateDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ReportTemplate} and its DTO {@link ReportTemplateDTO}.
 */
@Mapper(componentModel = "spring")
public interface ReportTemplateMapper extends EntityMapper<ReportTemplateDTO, ReportTemplate> {
    @Mapping(target = "mailTemplates", source = "mailTemplates", qualifiedByName = "mailTemplateTitleSet")
    @Mapping(target = "reportDefines", source = "reportDefines", qualifiedByName = "reportDefineTitleSet")
    ReportTemplateDTO toDto(ReportTemplate s);

    @Mapping(target = "removeMailTemplate", ignore = true)
    @Mapping(target = "removeReportDefine", ignore = true)
    ReportTemplate toEntity(ReportTemplateDTO reportTemplateDTO);

    @Named("mailTemplateTitle")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    MailTemplateDTO toDtoMailTemplateTitle(MailTemplate mailTemplate);

    @Named("mailTemplateTitleSet")
    default Set<MailTemplateDTO> toDtoMailTemplateTitleSet(Set<MailTemplate> mailTemplate) {
        return mailTemplate.stream().map(this::toDtoMailTemplateTitle).collect(Collectors.toSet());
    }

    @Named("reportDefineTitle")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    ReportDefineDTO toDtoReportDefineTitle(ReportDefine reportDefine);

    @Named("reportDefineTitleSet")
    default Set<ReportDefineDTO> toDtoReportDefineTitleSet(Set<ReportDefine> reportDefine) {
        return reportDefine.stream().map(this::toDtoReportDefineTitle).collect(Collectors.toSet());
    }
}
