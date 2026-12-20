package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.TableColumn;
import com.ocmms.cmms.service.dto.TableColumnDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TableColumn} and its DTO {@link TableColumnDTO}.
 */
@Mapper(componentModel = "spring")
public interface TableColumnMapper extends EntityMapper<TableColumnDTO, TableColumn> {}
