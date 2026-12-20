package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MailTemplate;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MailTemplate entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface MailTemplateRepository extends JpaRepository<MailTemplate, Long>, JpaSpecificationExecutor<MailTemplate> {}
