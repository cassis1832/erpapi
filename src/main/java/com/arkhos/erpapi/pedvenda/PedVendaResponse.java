package com.arkhos.erpapi.pedvenda;

import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
public class PedVendaResponse {
    private Integer id;

    private Integer nrPedido;

    private Integer entidadeId;

    private Integer filialId;

    private String descricao;

    private Boolean tpPedido;

    private Integer nrContrato;

    private String nrPedcli;

    private BigDecimal percDesconto;

    private BigDecimal vlDesconto;

    private BigDecimal vlFrete;

    private BigDecimal vlSeguro;

    private BigDecimal vlEmbal;

    private BigDecimal vlTotPed;

    private BigDecimal vlTotItens;

    private String codCondPag;

    private Integer parcelas;

    private String prazoEntrega;

    private Integer natOprId;

    private String natOperacao;

    private String contato;

    private String telefone;

    private String email;

    private String observacao;

    private OffsetDateTime dtEmissao;

    private OffsetDateTime dtEntrega;

    private Boolean isAprovado;

    private OffsetDateTime dtAprovacao;

    private OffsetDateTime dtValCot;

    private String prazoValCot;

    private OffsetDateTime dtMinfat;

    private OffsetDateTime dtLimFat;

    private OffsetDateTime dtDevolucao;

    private OffsetDateTime dtSuspensao;

    private Integer codPriori;

    private String logradouro;

    private String numero;

    private String complemento;

    private String bairro;

    private String localidade;

    private String estado;

    private String cep;

    private String pais;

    private String cgc;

    private String insEstadual;

    private BigDecimal percDesco2;

    private String condRedespa;

    private String cidadeCif;

    private Integer codPortador;

    private Integer modalidade;

    private Integer codMensagem;

    private String condEspec;

    private Integer codDesMerc;

    private String nomeTransp;

    private Integer tpPreco;

    private Boolean isFatPar;

    private BigDecimal vlLiqPed;

    private BigDecimal vlLiqAbe;

    private Boolean isAntecip;

    private BigDecimal distancia;

    private BigDecimal vlMerAbe;

    private String descSuspend;

    private String descBloqCr;

    private String descForcCr;

    private String nomeTrRed;

    private Integer tipCobDesp;

    private Integer codSitPre;

    private BigDecimal perDesIcms;

    private BigDecimal vlCredLib;

    private Boolean incDescTxt;

    private OffsetDateTime dtBaseFt;

    private Boolean isEntCompleta;

    private Boolean isCompleto;

    private BigDecimal vlDescontoTotal;

    private BigDecimal descValorPed;

    private Integer tipoFinId;

    private String condPag;

    private OffsetDateTime dtSituacao;

    private String situacao;

    private String obsEndereco;

    private Integer status;

    private OffsetDateTime createdAt;

    private Integer createdBy;

    private OffsetDateTime updatedAt;

    private Integer updatedBy;

    private OffsetDateTime deletedAt;

    private Integer deletedBy;

    private OffsetDateTime archivedAt;

    private Integer archivedBy;

}
