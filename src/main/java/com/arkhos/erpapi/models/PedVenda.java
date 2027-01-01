package com.arkhos.erpapi.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.SQLRestriction;
import jakarta.validation.constraints.NotNull;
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
@Table(name = "ped_venda", schema = "public")
@SQLRestriction("deleted_at IS NULL")
public class PedVenda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Integer id;

    @NotNull
    @Column(name = "nr_pedido", nullable = false)
    private Integer nrPedido;

    @NotNull
    @Column(name = "entidade_id", nullable = false)
    private Integer entidadeId;

    @Column(name = "filial_id")
    private Integer filialId;

    @Column(name = "descricao", length = 60)
    private String descricao;

    @Builder.Default
    @Column(name = "tp_pedido", nullable = false)
    private Boolean tpPedido = false;

    @Builder.Default
    @Column(name = "nr_contrato")
    private Integer nrContrato = 0;

    @Column(name = "nr_pedcli", length = 15)
    private String nrPedcli;

    @Builder.Default
    @Column(name = "perc_desconto", precision = 5, scale = 2)
    private BigDecimal percDesconto = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_desconto", precision = 15, scale = 2)
    private BigDecimal vlDesconto = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_frete", precision = 14, scale = 2)
    private BigDecimal vlFrete = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_seguro", precision = 14, scale = 2)
    private BigDecimal vlSeguro = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_embal", precision = 14, scale = 2)
    private BigDecimal vlEmbal = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_tot_ped", precision = 20, scale = 2)
    private BigDecimal vlTotPed = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_tot_itens", precision = 13, scale = 5)
    private BigDecimal vlTotItens = BigDecimal.ZERO;

    @Column(name = "cod_cond_pag", length = 40)
    private String codCondPag;

    @Builder.Default
    @Column(name = "parcelas")
    private Integer parcelas = 1;

    @Column(name = "prazo_entrega", length = 30)
    private String prazoEntrega;

    @Column(name = "nat_opr_id")
    private Integer natOprId;

    @Column(name = "nat_operacao", length = 6)
    private String natOperacao;

    @Column(name = "contato", length = 25)
    private String contato;

    @Column(name = "telefone", length = 40)
    private String telefone;

    @Column(name = "email", length = 40)
    private String email;

    @Column(name = "observacao", length = 2000)
    private String observacao;

    @Column(name = "dt_emissao")
    private OffsetDateTime dtEmissao;

    @Column(name = "dt_entrega")
    private OffsetDateTime dtEntrega;

    @Builder.Default
    @Column(name = "is_aprovado")
    private Boolean isAprovado = false;

    @Column(name = "dt_aprovacao")
    private OffsetDateTime dtAprovacao;

    @Column(name = "dt_val_cot")
    private OffsetDateTime dtValCot;

    @Column(name = "prazo_val_cot", length = 30)
    private String prazoValCot;

    @Column(name = "dt_minfat")
    private OffsetDateTime dtMinfat;

    @Column(name = "dt_lim_fat")
    private OffsetDateTime dtLimFat;

    @Column(name = "dt_devolucao")
    private OffsetDateTime dtDevolucao;

    @Column(name = "dt_suspensao")
    private OffsetDateTime dtSuspensao;

    @Builder.Default
    @Column(name = "cod_priori")
    private Integer codPriori = 0;

    @Column(name = "logradouro", length = 80)
    private String logradouro;

    @Column(name = "numero", length = 15)
    private String numero;

    @Column(name = "complemento", length = 45)
    private String complemento;

    @Column(name = "bairro", length = 30)
    private String bairro;

    @Column(name = "localidade", length = 50)
    private String localidade;

    @Column(name = "estado", length = 4)
    private String estado;

    @Column(name = "cep", length = 12)
    private String cep;

    @Builder.Default
    @Column(name = "pais", length = 20)
    private String pais = "Brasil";

    @Column(name = "cgc", length = 19)
    private String cgc;

    @Column(name = "ins_estadual", length = 19)
    private String insEstadual;

    @Builder.Default
    @Column(name = "perc_desco2", precision = 5, scale = 2)
    private BigDecimal percDesco2 = BigDecimal.ZERO;

    @Column(name = "cond_redespa", length = 2000)
    private String condRedespa;

    @Column(name = "cidade_cif", length = 50)
    private String cidadeCif;

    @Builder.Default
    @Column(name = "cod_portador")
    private Integer codPortador = 0;

    @Builder.Default
    @Column(name = "modalidade")
    private Integer modalidade = 0;

    @Builder.Default
    @Column(name = "cod_mensagem")
    private Integer codMensagem = 0;

    @Column(name = "cond_espec", length = 2000)
    private String condEspec;

    @Builder.Default
    @Column(name = "cod_des_merc")
    private Integer codDesMerc = 1;

    @Column(name = "nome_transp", length = 20)
    private String nomeTransp;

    @Builder.Default
    @Column(name = "tp_preco")
    private Integer tpPreco = 1;

    @Builder.Default
    @Column(name = "is_fat_par")
    private Boolean isFatPar = false;

    @Builder.Default
    @Column(name = "vl_liq_ped", precision = 20, scale = 2)
    private BigDecimal vlLiqPed = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_liq_abe", precision = 20, scale = 2)
    private BigDecimal vlLiqAbe = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "is_antecip")
    private Boolean isAntecip = false;

    @Builder.Default
    @Column(name = "distancia", precision = 7, scale = 1)
    private BigDecimal distancia = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_mer_abe", precision = 21, scale = 2)
    private BigDecimal vlMerAbe = BigDecimal.ZERO;

    @Column(name = "desc_suspend", length = 2000)
    private String descSuspend;

    @Column(name = "desc_bloq_cr", length = 76)
    private String descBloqCr;

    @Column(name = "desc_forc_cr", length = 76)
    private String descForcCr;

    @Column(name = "nome_tr_red", length = 12)
    private String nomeTrRed;

    @Builder.Default
    @Column(name = "tip_cob_desp")
    private Integer tipCobDesp = 1;

    @Builder.Default
    @Column(name = "cod_sit_pre")
    private Integer codSitPre = 1;

    @Builder.Default
    @Column(name = "per_des_icms", precision = 6, scale = 3)
    private BigDecimal perDesIcms = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "vl_cred_lib", precision = 12, scale = 2)
    private BigDecimal vlCredLib = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "inc_desc_txt")
    private Boolean incDescTxt = false;

    @Column(name = "dt_base_ft")
    private OffsetDateTime dtBaseFt;

    @Builder.Default
    @Column(name = "is_ent_completa")
    private Boolean isEntCompleta = false;

    @Builder.Default
    @Column(name = "is_completo")
    private Boolean isCompleto = false;

    @Builder.Default
    @Column(name = "vl_desconto_total", precision = 19, scale = 2)
    private BigDecimal vlDescontoTotal = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "desc_valor_ped", precision = 13, scale = 5)
    private BigDecimal descValorPed = BigDecimal.ZERO;

    @Column(name = "tipo_fin_id")
    private Integer tipoFinId;

    @Column(name = "cond_pag", length = 45)
    private String condPag;

    @Column(name = "dt_situacao")
    private OffsetDateTime dtSituacao;

    @Column(name = "situacao", length = 45)
    private String situacao;

    @Column(name = "obs_endereco", length = 100)
    private String obsEndereco;

    @Column(name = "status")
    private Integer status;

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
