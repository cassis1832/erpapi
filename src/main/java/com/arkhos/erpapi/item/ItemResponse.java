package com.arkhos.erpapi.item;

import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
public class ItemResponse {
    private Integer id;

    private String codItem;

    private String descricao;

    private String codUniMed;

    private Boolean isFraciona;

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

    private OffsetDateTime createdAt;

    private Integer createdBy;

    private OffsetDateTime updatedAt;

    private Integer updatedBy;

    private OffsetDateTime deletedAt;

    private Integer deletedBy;

    private OffsetDateTime archivedAt;

    private Integer archivedBy;

}
