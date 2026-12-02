package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.LotoGeneralInformation;
import com.ocmms.cmms.service.dto.LotoGeneralInformationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link LotoGeneralInformation} and its DTO {@link LotoGeneralInformationDTO}.
 */
@Mapper(componentModel = "spring")
public interface LotoGeneralInformationMapper extends EntityMapper<LotoGeneralInformationDTO, LotoGeneralInformation> {}
