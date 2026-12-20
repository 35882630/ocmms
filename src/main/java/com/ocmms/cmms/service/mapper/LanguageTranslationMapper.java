package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.LanguageTranslation;
import com.ocmms.cmms.service.dto.LanguageTranslationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link LanguageTranslation} and its DTO {@link LanguageTranslationDTO}.
 */
@Mapper(componentModel = "spring")
public interface LanguageTranslationMapper extends EntityMapper<LanguageTranslationDTO, LanguageTranslation> {}
