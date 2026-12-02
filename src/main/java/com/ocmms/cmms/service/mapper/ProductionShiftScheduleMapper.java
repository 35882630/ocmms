package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.ProcessOrder;
import com.ocmms.cmms.domain.ProductionShiftSchedule;
import com.ocmms.cmms.domain.WorkShift;
import com.ocmms.cmms.service.dto.PlantSectionDTO;
import com.ocmms.cmms.service.dto.ProcessOrderDTO;
import com.ocmms.cmms.service.dto.ProductionShiftScheduleDTO;
import com.ocmms.cmms.service.dto.WorkShiftDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProductionShiftSchedule} and its DTO {@link ProductionShiftScheduleDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProductionShiftScheduleMapper extends EntityMapper<ProductionShiftScheduleDTO, ProductionShiftSchedule> {
    @Mapping(target = "workShift", source = "workShift", qualifiedByName = "workShiftShiftCode")
    @Mapping(target = "plantSection", source = "plantSection", qualifiedByName = "plantSectionCode")
    @Mapping(target = "processOrder", source = "processOrder", qualifiedByName = "processOrderProcessOrder")
    ProductionShiftScheduleDTO toDto(ProductionShiftSchedule s);

    @Named("workShiftShiftCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "shiftCode", source = "shiftCode")
    WorkShiftDTO toDtoWorkShiftShiftCode(WorkShift workShift);

    @Named("plantSectionCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    PlantSectionDTO toDtoPlantSectionCode(PlantSection plantSection);

    @Named("processOrderProcessOrder")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "processOrder", source = "processOrder")
    ProcessOrderDTO toDtoProcessOrderProcessOrder(ProcessOrder processOrder);
}
