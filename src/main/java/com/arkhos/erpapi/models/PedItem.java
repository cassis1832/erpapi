package com.arkhos.erpapi.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ped_item", schema = "public")
public class PedItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Integer id;

    @Column(name = "ped_venda_id", nullable = false)
    private Integer pedVendaId;

    @Builder.Default
    @Column(name = "nr_sequencia")
    private Integer nrSequencia = 0;

    @Column(name = "item_id", nullable = false)
    private Integer itemId;

    @Column(name = "cod_item", nullable = false, length = 15)
    private String codItem;

    @Column(name = "dt_entrega")
    private OffsetDateTime dtEntrega;

    @Builder.Default
    @Column(name = "vl_pretab", precision = 19, scale = 10)
    private BigDecimal vlPretab = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_preuni", precision = 19, scale = 10)
    private BigDecimal vlPreuni = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "qt_pedida", precision = 12, scale = 4)
    private BigDecimal qtPedida = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "qt_atendida", precision = 12, scale = 4)
    private BigDecimal qtAtendida = BigDecimal.ZERO;

    @Column(name = "dt_aprovacao")
    private OffsetDateTime dtAprovacao;

    @Builder.Default
    @Column(name = "nr_ordem")
    private Integer nrOrdem = 0;

    @Column(name = "dt_entorig")
    private OffsetDateTime dtEntorig;

    @Column(name = "dt_suspensao")
    private OffsetDateTime dtSuspensao;

    @Builder.Default
    @Column(name = "qt_devolvida", precision = 12, scale = 4)
    private BigDecimal qtDevolvida = BigDecimal.ZERO;

    @Column(name = "dt_devolucao")
    private OffsetDateTime dtDevolucao;

    @Column(name = "desc_devol", length = 2000)
    private String descDevol;

    @Builder.Default
    @Column(name = "vl_preori", precision = 19, scale = 10)
    private BigDecimal vlPreori = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "per_des_item", precision = 9, scale = 6)
    private BigDecimal perDesItem = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "per_minfat", precision = 4, scale = 2)
    private BigDecimal perMinfat = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "cod_sit_item")
    private Integer codSitItem = 1;

    @Builder.Default
    @Column(name = "aliquota_ipi", precision = 5, scale = 2)
    private BigDecimal aliquotaIpi = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "is_icm_ret")
    private Boolean isIcmRet = false;

    @Builder.Default
    @Column(name = "vl_merc_abe", precision = 20, scale = 10)
    private BigDecimal vlMercAbe = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_liq_it", precision = 20, scale = 10)
    private BigDecimal vlLiqIt = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_liq_abe", precision = 20, scale = 10)
    private BigDecimal vlLiqAbe = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_totitem", precision = 20, scale = 10)
    private BigDecimal vlTotitem = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "per_des_icms", precision = 8, scale = 5)
    private BigDecimal perDesIcms = BigDecimal.ZERO;

    @Column(name = "nat_operacao", length = 6)
    private String natOperacao;

    @Builder.Default
    @Column(name = "tipo_atend")
    private Integer tipoAtend = 1;

    @Builder.Default
    @Column(name = "ind_componen")
    private Integer indComponen = 1;

    @Builder.Default
    @Column(name = "qt_fatenf", precision = 12, scale = 4)
    private BigDecimal qtFatenf = BigDecimal.ZERO;

    @Column(name = "cod_refer", length = 30)
    private String codRefer;

    @Builder.Default
    @Column(name = "qt_transfer", precision = 12, scale = 4)
    private BigDecimal qtTransfer = BigDecimal.ZERO;

    @Column(name = "desc_txt", length = 50)
    private String descTxt;

    @Builder.Default
    @Column(name = "qt_alocada", precision = 12, scale = 4)
    private BigDecimal qtAlocada = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "cod_sit_pre")
    private Integer codSitPre = 1;

    @Column(name = "dt_max_fat")
    private OffsetDateTime dtMaxFat;

    @Builder.Default
    @Column(name = "tp_aloc_lote")
    private Integer tpAlocLote = 1;

    @Column(name = "dt_min_fat")
    private OffsetDateTime dtMinFat;

    @Builder.Default
    @Column(name = "esp_ped")
    private Integer espPed = 1;

    @Builder.Default
    @Column(name = "perc_fornec", precision = 5, scale = 2)
    private BigDecimal percFornec = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "qt_lote_min", precision = 13, scale = 4)
    private BigDecimal qtLoteMin = BigDecimal.ZERO;

    @Column(name = "cod_entrega", length = 12)
    private String codEntrega;

    @Builder.Default
    @Column(name = "cd_origem")
    private Integer cdOrigem = 1;

    @Builder.Default
    @Column(name = "nr_ord_produ")
    private Integer nrOrdProdu = 0;

    @Builder.Default
    @Column(name = "nr_programa")
    private Integer nrPrograma = 0;

    @Builder.Default
    @Column(name = "qt_trans_mp", precision = 12, scale = 4)
    private BigDecimal qtTransMp = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "cod_isencao")
    private Integer codIsencao = 0;

    @Builder.Default
    @Column(name = "qt_ordens", precision = 12, scale = 4)
    private BigDecimal qtOrdens = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_desconto", precision = 15, scale = 10)
    private BigDecimal vlDesconto = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "cod_cond_esp")
    private Integer codCondEsp = 0;

    @Builder.Default
    @Column(name = "cod_sit_com")
    private Integer codSitCom = 1;

    @Column(name = "motivo_alt_sit_quota", length = 2000)
    private String motivoAltSitQuota;

    @Builder.Default
    @Column(name = "is_usa_tabela_desconto")
    private Boolean isUsaTabelaDesconto = false;

    @Builder.Default
    @Column(name = "val_pct_desconto_tab_preco", precision = 12, scale = 10)
    private BigDecimal valPctDescontoTabPreco = BigDecimal.ZERO;

    @Column(name = "des_pct_desconto_inform", length = 50)
    private String desPctDescontoInform;

    @Builder.Default
    @Column(name = "val_desconto_inform", precision = 19, scale = 10)
    private BigDecimal valDescontoInform = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "val_pct_desconto_total", precision = 13, scale = 10)
    private BigDecimal valPctDescontoTotal = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "is_concede_bonif_qtd")
    private Boolean isConcedeBonifQtd = false;

    @Builder.Default
    @Column(name = "val_pct_bonif", precision = 12, scale = 10)
    private BigDecimal valPctBonif = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "val_pct_desconto_periodo", precision = 12, scale = 10)
    private BigDecimal valPctDescontoPeriodo = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "val_pct_desconto_prazo", precision = 12, scale = 10)
    private BigDecimal valPctDescontoPrazo = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "val_desconto_total", precision = 19, scale = 10)
    private BigDecimal valDescontoTotal = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "val_desconto_bonif", precision = 19, scale = 10)
    private BigDecimal valDescontoBonif = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "num_sequencia_bonif")
    private Integer numSequenciaBonif = 0;

    @Builder.Default
    @Column(name = "val_desconto_1", precision = 19, scale = 10)
    private BigDecimal valDesconto1 = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "val_desconto_2", precision = 19, scale = 10)
    private BigDecimal valDesconto2 = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "val_desconto_3", precision = 19, scale = 10)
    private BigDecimal valDesconto3 = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "val_desconto_4", precision = 19, scale = 10)
    private BigDecimal valDesconto4 = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "val_desconto_5", precision = 19, scale = 10)
    private BigDecimal valDesconto5 = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "qt_un_fat", precision = 12, scale = 4)
    private BigDecimal qtUnFat = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_preori_un_fat", precision = 19, scale = 10)
    private BigDecimal vlPreoriUnFat = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "cod_mot_canc_cot")
    private Integer codMotCancCot = 0;

    @Column(name = "user_aprov_cot", length = 12)
    private String userAprovCot;

    @Column(name = "desc_lib_preco", length = 76)
    private String descLibPreco;

    @Column(name = "endereco_text", length = 2000)
    private String enderecoText;

    @Column(name = "des_un_medida", length = 2)
    private String desUnMedida;

    @Builder.Default
    @Column(name = "dec_ftconv_unest", precision = 30, scale = 0)
    private BigDecimal decFtconvUnest = BigDecimal.ZERO;

    @Column(name = "cod_class_fis", length = 30)
    private String codClassFis;

    @Builder.Default
    @Column(name = "is_canc_saldo")
    private Boolean isCancSaldo = false;

    @Builder.Default
    @Column(name = "val_aliq_iss", precision = 7, scale = 2)
    private BigDecimal valAliqIss = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "val_ipi", precision = 14, scale = 4)
    private BigDecimal valIpi = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "val_frete", precision = 14, scale = 2)
    private BigDecimal valFrete = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "val_seguro", precision = 14, scale = 2)
    private BigDecimal valSeguro = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "val_embal", precision = 14, scale = 2)
    private BigDecimal valEmbal = BigDecimal.ZERO;
    @Column(name = "cod_unid_negoc", length = 3)
    private String codUnidNegoc;
    @Builder.Default
    @Column(name = "val_tax_ptlidad", precision = 5, scale = 2)
    private BigDecimal valTaxPtlidad = BigDecimal.ZERO;
    @Builder.Default
    @Column(name = "val_tax_apldo", precision = 5, scale = 2)
    private BigDecimal valTaxApldo = BigDecimal.ZERO;
    @Builder.Default
    @Column(name = "val_preco_suger", precision = 19, scale = 10)
    private BigDecimal valPrecoSuger = BigDecimal.ZERO;
    @Column(name = "cod_ord_compra", length = 15)
    private String codOrdCompra;
    @Builder.Default
    @Column(name = "tp_preco")
    private Integer tpPreco = 1;
    @Builder.Default
    @Column(name = "situacao")
    private Integer situacao = 0;
    @Column(name = "observacao", length = 2000)
    private String observacao;
    @Column(name = "status")
    private Integer status;
    @Builder.Default
    @Column(name = "dt_criacao")
    private OffsetDateTime dtCriacao = OffsetDateTime.now();
    // --- Campos de Auditoria e Soft Delete ---
    @Column(name = "created_at")
    private OffsetDateTime createdAt;
    @Column(name = "created_by")
    private Integer createdBy;
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;
    @Column(name = "updated_by")
    private Integer updatedBy;
    @Column(name = "deleted_at")
    private OffsetDateTime deletedAt;
    @Column(name = "deleted_by")
    private Integer deletedBy;
    @Column(name = "archived_at")
    private OffsetDateTime archivedAt;
    @Column(name = "archived_by")
    private Integer archivedBy;
}
