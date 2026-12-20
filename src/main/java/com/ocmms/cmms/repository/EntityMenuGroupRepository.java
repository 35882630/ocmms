package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.EntityMenuGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntityMenuGroupRepository extends JpaRepository<EntityMenuGroup, Long> {
    boolean existsByCode(String code);

    boolean existsByCodeAndIdNot(String code, Long id);
}
