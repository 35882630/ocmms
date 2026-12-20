package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.LanguageTranslation;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the LanguageTranslation entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface LanguageTranslationRepository
    extends JpaRepository<LanguageTranslation, Long>, JpaSpecificationExecutor<LanguageTranslation> {}
