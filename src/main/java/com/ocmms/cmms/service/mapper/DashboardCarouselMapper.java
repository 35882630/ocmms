package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.DashboardCarousel;
import com.ocmms.cmms.service.dto.DashboardCarouselDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DashboardCarousel} and its DTO {@link DashboardCarouselDTO}.
 */
@Mapper(componentModel = "spring")
public interface DashboardCarouselMapper extends EntityMapper<DashboardCarouselDTO, DashboardCarousel> {}
