package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.domain.WorkTaskCategory;
import com.ocmms.cmms.service.dto.WorkTaskCategoryDTO;
import com.ocmms.cmms.service.dto.WorkTaskDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link WorkTaskCategory} and its DTO {@link WorkTaskCategoryDTO}.
 */
@Mapper(componentModel = "spring")
public interface WorkTaskCategoryMapper extends EntityMapper<WorkTaskCategoryDTO, WorkTaskCategory> {
    @Mapping(target = "workTasks", source = "workTasks", qualifiedByName = "workTaskIdSet")
    WorkTaskCategoryDTO toDto(WorkTaskCategory s);

    @Mapping(target = "workTasks", ignore = true)
    @Mapping(target = "removeWorkTask", ignore = true)
    WorkTaskCategory toEntity(WorkTaskCategoryDTO workTaskCategoryDTO);

    @Named("workTaskId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    WorkTaskDTO toDtoWorkTaskId(WorkTask workTask);

    @Named("workTaskIdSet")
    default Set<WorkTaskDTO> toDtoWorkTaskIdSet(Set<WorkTask> workTask) {
        return workTask.stream().map(this::toDtoWorkTaskId).collect(Collectors.toSet());
    }
}
