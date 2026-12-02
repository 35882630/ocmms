package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.DashboardTopic;
import com.ocmms.cmms.service.dto.DashboardTopicDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DashboardTopic} and its DTO {@link DashboardTopicDTO}.
 */
@Mapper(componentModel = "spring")
public interface DashboardTopicMapper extends EntityMapper<DashboardTopicDTO, DashboardTopic> {}
