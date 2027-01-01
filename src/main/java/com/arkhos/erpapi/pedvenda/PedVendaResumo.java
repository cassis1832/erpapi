package com.arkhos.erpapi.pedvenda;

import java.math.BigDecimal;

public interface PedVendaResumo {

    Integer getNrPedido();

    String getDescricao();

    Boolean getTpPedido();

    String getNomeEntd();

    BigDecimal getVlTotPed();
}
