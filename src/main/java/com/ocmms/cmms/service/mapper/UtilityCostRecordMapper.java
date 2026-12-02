package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Currency;
import com.ocmms.cmms.domain.UtilityCostRecord;
import com.ocmms.cmms.domain.UtilityMeter;
import com.ocmms.cmms.service.dto.CurrencyDTO;
import com.ocmms.cmms.service.dto.UtilityCostRecordDTO;
import com.ocmms.cmms.service.dto.UtilityMeterDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link UtilityCostRecord} and its DTO {@link UtilityCostRecordDTO}.
 */
@Mapper(componentModel = "spring")
public interface UtilityCostRecordMapper extends EntityMapper<UtilityCostRecordDTO, UtilityCostRecord> {
    @Mapping(target = "meter", source = "meter", qualifiedByName = "utilityMeterMeterCode")
    @Mapping(target = "currency", source = "currency", qualifiedByName = "currencyCode")
    UtilityCostRecordDTO toDto(UtilityCostRecord s);

    @Named("utilityMeterMeterCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "meterCode", source = "meterCode")
    UtilityMeterDTO toDtoUtilityMeterMeterCode(UtilityMeter utilityMeter);

    @Named("currencyCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    CurrencyDTO toDtoCurrencyCode(Currency currency);
}
