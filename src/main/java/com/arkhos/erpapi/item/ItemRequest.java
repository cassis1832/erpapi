package com.arkhos.erpapi.item;

import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
public class ItemRequest {
    @NotBlank(message = "O codigo do item e obrigatorio")
    @Size(max = 15)
    private String codItem;

    @NotBlank(message = "A descricao do item e obrigatoria")
    @Size(max = 60)
    private String descricao;

    @NotBlank(message = "A unidade de medida e obrigatoria")
    @Size(max = 6)
    private String codUniMed;

    @NotNull(message = "Informe se o item permite fracionamento")
    private Boolean isFraciona;

    @NotBlank(message = "O tipo do item e obrigatorio")
    @Size(max = 2)
    private String codTipoItem;

    private BigDecimal precoVenda;

    private OffsetDateTime dtPrecoVenda;

    private BigDecimal precoCompra;

    private OffsetDateTime dtPrecoCompra;

    private String gtin;

    private String codFamilia;

    private Boolean isItemFat;

    private BigDecimal precoUltEnt;

    private OffsetDateTime dtUltEnt;

    private Boolean isComprado;

    private Integer resCompra;

    private Integer resFabric;

    private String codNcm;

    private String exNcm;

    private BigDecimal aliquotaIpi;

    private Integer codTribIpi;

    private Boolean isIpiDife;

    private Integer codOrigem;

    private Integer codTribIcm;

    private Integer codTribIss;

    private BigDecimal aliquotaIss;

    private BigDecimal loteMulven;

    private BigDecimal pesoLiquido;

    private BigDecimal pesoBruto;

    private BigDecimal comprim;

    private BigDecimal largura;

    private BigDecimal altura;

    private BigDecimal volume;

    private BigDecimal perRestIcms;

    private String nivRestIcms;

    private BigDecimal quantPacote;

    private String codLocaliz;

    private OffsetDateTime dtLiberac;

    private OffsetDateTime dtObsol;

    private String usuarioObsol;

    private Integer tipoFinEntId;

    private Integer tipoFinSaiId;

    private String narrativa;

    private BigDecimal loteEcon;

    private BigDecimal loteMinVda;

    private BigDecimal loteMinCpa;

    private String origem;

    private Integer tempoRessup;

    private Integer prazoEntrega;

    private String situacao;

    private Boolean isLibCompra;

    private Boolean isLibVenda;

    private Boolean isLibProducao;

}
