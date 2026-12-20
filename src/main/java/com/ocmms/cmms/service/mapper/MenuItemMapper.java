package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MenuItem;
import com.ocmms.cmms.service.dto.MenuItemDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MenuItem} and its DTO {@link MenuItemDTO}.
 */
@Mapper(componentModel = "spring")
public interface MenuItemMapper extends EntityMapper<MenuItemDTO, MenuItem> {
    @Mapping(target = "menuItem", source = "menuItem", qualifiedByName = "menuItemCode")
    MenuItemDTO toDto(MenuItem s);

    @Named("menuItemCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    MenuItemDTO toDtoMenuItemCode(MenuItem menuItem);
}
