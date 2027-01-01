package com.arkhos.erpapi.item;

import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ItemMapper {

    @ObjectFactory
    default Item novaEntidade() {
        return Item.builder().build();
    }

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Item paraEntidade(ItemRequest request);

    ItemResponse paraResposta(Item item);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deletedBy", ignore = true)
    @Mapping(target = "archivedAt", ignore = true)
    @Mapping(target = "archivedBy", ignore = true)
    void atualizar(ItemRequest dados, @MappingTarget Item atual);
}
