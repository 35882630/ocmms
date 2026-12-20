package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.ObservationHazardous;
import com.ocmms.cmms.domain.ObservationStatus;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.domain.WorkTaskCategory;
import com.ocmms.cmms.domain.WorkTaskPriority;
import com.ocmms.cmms.service.dto.EquipmentDTO;
import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
import com.ocmms.cmms.service.dto.ObservationHazardousDTO;
import com.ocmms.cmms.service.dto.ObservationStatusDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.WorkTaskCategoryDTO;
import com.ocmms.cmms.service.dto.WorkTaskDTO;
import com.ocmms.cmms.service.dto.WorkTaskPriorityDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link WorkTask} and its DTO {@link WorkTaskDTO}.
 */
@Mapper(componentModel = "spring")
public interface WorkTaskMapper extends EntityMapper<WorkTaskDTO, WorkTask> {
    @Mapping(target = "observationHazardous", source = "observationHazardous", qualifiedByName = "observationHazardousDescription")
    @Mapping(target = "workTaskPriority", source = "workTaskPriority", qualifiedByName = "workTaskPriorityPriority")
    @Mapping(target = "owner", source = "owner", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "observationStatus", source = "observationStatus", qualifiedByName = "observationStatusCode")
    @Mapping(target = "approver", source = "approver", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "functionalLocations", source = "functionalLocations", qualifiedByName = "functionalLocationTagSet")
    @Mapping(target = "equipments", source = "equipments", qualifiedByName = "equipmentTagSet")
    @Mapping(target = "workTaskCategorieses", source = "workTaskCategorieses", qualifiedByName = "workTaskCategoryDescriptionSet")
    WorkTaskDTO toDto(WorkTask s);

    @Mapping(target = "removeFunctionalLocation", ignore = true)
    @Mapping(target = "removeEquipment", ignore = true)
    @Mapping(target = "removeWorkTaskCategories", ignore = true)
    WorkTask toEntity(WorkTaskDTO workTaskDTO);

    @Named("observationHazardousDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    ObservationHazardousDTO toDtoObservationHazardousDescription(ObservationHazardous observationHazardous);

    @Named("workTaskPriorityPriority")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "priority", source = "priority")
    WorkTaskPriorityDTO toDtoWorkTaskPriorityPriority(WorkTaskPriority workTaskPriority);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("observationStatusCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    ObservationStatusDTO toDtoObservationStatusCode(ObservationStatus observationStatus);

    @Named("functionalLocationTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    FunctionalLocationDTO toDtoFunctionalLocationTag(FunctionalLocation functionalLocation);

    @Named("functionalLocationTagSet")
    default Set<FunctionalLocationDTO> toDtoFunctionalLocationTagSet(Set<FunctionalLocation> functionalLocation) {
        return functionalLocation.stream().map(this::toDtoFunctionalLocationTag).collect(Collectors.toSet());
    }

    @Named("equipmentTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    EquipmentDTO toDtoEquipmentTag(Equipment equipment);

    @Named("equipmentTagSet")
    default Set<EquipmentDTO> toDtoEquipmentTagSet(Set<Equipment> equipment) {
        return equipment.stream().map(this::toDtoEquipmentTag).collect(Collectors.toSet());
    }

    @Named("workTaskCategoryDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    WorkTaskCategoryDTO toDtoWorkTaskCategoryDescription(WorkTaskCategory workTaskCategory);

    @Named("workTaskCategoryDescriptionSet")
    default Set<WorkTaskCategoryDTO> toDtoWorkTaskCategoryDescriptionSet(Set<WorkTaskCategory> workTaskCategory) {
        return workTaskCategory.stream().map(this::toDtoWorkTaskCategoryDescription).collect(Collectors.toSet());
    }
}
