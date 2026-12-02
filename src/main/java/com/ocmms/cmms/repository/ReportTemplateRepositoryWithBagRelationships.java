package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ReportTemplate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface ReportTemplateRepositoryWithBagRelationships {
    Optional<ReportTemplate> fetchBagRelationships(Optional<ReportTemplate> reportTemplate);

    List<ReportTemplate> fetchBagRelationships(List<ReportTemplate> reportTemplates);

    Page<ReportTemplate> fetchBagRelationships(Page<ReportTemplate> reportTemplates);
}
