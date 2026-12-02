package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaterialDiscipline;
import com.ocmms.cmms.service.dto.MaterialDisciplineDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaterialDiscipline} and its DTO {@link MaterialDisciplineDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaterialDisciplineMapper extends EntityMapper<MaterialDisciplineDTO, MaterialDiscipline> {}
