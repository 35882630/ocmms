package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ReportTemplate;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ReportTemplate entity.
 *
 * When extending this class, extend ReportTemplateRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
@JaversSpringDataAuditable
public interface ReportTemplateRepository
    extends ReportTemplateRepositoryWithBagRelationships, JpaRepository<ReportTemplate, Long>, JpaSpecificationExecutor<ReportTemplate>
{
    default Optional<ReportTemplate> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findById(id));
    }

    default List<ReportTemplate> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAll());
    }

    default Page<ReportTemplate> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAll(pageable));
    }
}
