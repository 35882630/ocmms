package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.AbcIndicator;
import com.ocmms.cmms.domain.InstockType;
import com.ocmms.cmms.domain.MaterialCategory;
import com.ocmms.cmms.domain.MaterialDiscipline;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.MaterialType;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.domain.UnspscCode;
import com.ocmms.cmms.service.dto.AbcIndicatorDTO;
import com.ocmms.cmms.service.dto.InstockTypeDTO;
import com.ocmms.cmms.service.dto.MaterialCategoryDTO;
import com.ocmms.cmms.service.dto.MaterialDisciplineDTO;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.dto.MaterialTypeDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import com.ocmms.cmms.service.dto.UnspscCodeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaterialInventory} and its DTO {@link MaterialInventoryDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaterialInventoryMapper extends EntityMapper<MaterialInventoryDTO, MaterialInventory> {
    @Mapping(target = "owner", source = "owner", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "abcIndicator", source = "abcIndicator", qualifiedByName = "abcIndicatorIndicator")
    @Mapping(target = "unitOfMeasure", source = "unitOfMeasure", qualifiedByName = "unitOfMeasureMeasurement")
    @Mapping(target = "materialType", source = "materialType", qualifiedByName = "materialTypeDescription")
    @Mapping(target = "materialDiscipline", source = "materialDiscipline", qualifiedByName = "materialDisciplineDescription")
    @Mapping(target = "materialCategory", source = "materialCategory", qualifiedByName = "materialCategoryDescription")
    @Mapping(target = "instockType", source = "instockType", qualifiedByName = "instockTypeDescription")
    @Mapping(target = "unspscCode", source = "unspscCode", qualifiedByName = "unspscCodeCode")
    MaterialInventoryDTO toDto(MaterialInventory s);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("abcIndicatorIndicator")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "indicator", source = "indicator")
    AbcIndicatorDTO toDtoAbcIndicatorIndicator(AbcIndicator abcIndicator);

    @Named("unitOfMeasureMeasurement")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "measurement", source = "measurement")
    UnitOfMeasureDTO toDtoUnitOfMeasureMeasurement(UnitOfMeasure unitOfMeasure);

    @Named("materialTypeDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    MaterialTypeDTO toDtoMaterialTypeDescription(MaterialType materialType);

    @Named("materialDisciplineDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    MaterialDisciplineDTO toDtoMaterialDisciplineDescription(MaterialDiscipline materialDiscipline);

    @Named("materialCategoryDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    MaterialCategoryDTO toDtoMaterialCategoryDescription(MaterialCategory materialCategory);

    @Named("instockTypeDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    InstockTypeDTO toDtoInstockTypeDescription(InstockType instockType);

    @Named("unspscCodeCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    UnspscCodeDTO toDtoUnspscCodeCode(UnspscCode unspscCode);
}
