package com.arkhos.erpapi.pedvenda;

import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface PedVendaMapper {

    @ObjectFactory
    default PedVenda novaEntidade() {
        return PedVenda.builder().build();
    }

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    PedVenda paraEntidade(PedVendaRequest request);

    PedVendaResponse paraResposta(PedVenda pedido);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deletedBy", ignore = true)
    @Mapping(target = "archivedAt", ignore = true)
    @Mapping(target = "archivedBy", ignore = true)
    void atualizar(PedVendaRequest dados, @MappingTarget PedVenda atual);
}
