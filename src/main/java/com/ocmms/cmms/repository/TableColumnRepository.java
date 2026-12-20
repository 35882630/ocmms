package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.TableColumn;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TableColumn entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface TableColumnRepository extends JpaRepository<TableColumn, Long>, JpaSpecificationExecutor<TableColumn> {}
