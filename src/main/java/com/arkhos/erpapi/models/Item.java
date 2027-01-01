package com.arkhos.erpapi.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.UpdateTimestamp;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "item", schema = "public")
@SQLRestriction("deleted_at IS NULL")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;

    @NotBlank(message = "O código do item é obrigatório")
    @Size(max = 15)
    @Column(name = "cod_item", length = 15, nullable = false)
    private String codItem;

    @NotBlank(message = "A descrição do item é obrigatória")
    @Size(max = 60)
    @Column(name = "descricao", length = 60, nullable = false)
    private String descricao;

    @Builder.Default
    @NotBlank(message = "A unidade de medida é obrigatória")
    @Size(max = 6)
    @Column(name = "cod_uni_med", length = 6, nullable = false)
    private String codUniMed = "UN";

    @NotNull(message = "Informe se o item permite fracionamento")
    @Builder.Default
    @Column(name = "is_fraciona", nullable = false)
    private Boolean isFraciona = true;

    @NotBlank(message = "O tipo do item é obrigatório")
    @Size(max = 2)
    @Column(name = "cod_tipo_item", length = 2, nullable = false)
    private String codTipoItem;

    @Builder.Default
    @Column(name = "preco_venda", precision = 15, scale = 4)
    private BigDecimal precoVenda = BigDecimal.ZERO;

    @Column(name = "dt_preco_venda")
    private OffsetDateTime dtPrecoVenda;

    @Builder.Default
    @Column(name = "preco_compra", precision = 15, scale = 4)
    private BigDecimal precoCompra = BigDecimal.ZERO;

    @Column(name = "dt_preco_compra")
    private OffsetDateTime dtPrecoCompra;

    @Column(name = "gtin", length = 14)
    private String gtin;

    @Column(name = "cod_familia", length = 20)
    private String codFamilia;

    @Builder.Default
    @Column(name = "is_item_fat", nullable = false)
    private Boolean isItemFat = true;

    @Builder.Default
    @Column(name = "preco_ult_ent", precision = 15, scale = 4)
    private BigDecimal precoUltEnt = BigDecimal.ZERO;

    @Column(name = "dt_ult_ent")
    private OffsetDateTime dtUltEnt;

    @Column(name = "is_comprado")
    private Boolean isComprado;

    @Builder.Default
    @Column(name = "res_compra")
    private Integer resCompra = 0;

    @Builder.Default
    @Column(name = "res_fabric")
    private Integer resFabric = 0;

    @Column(name = "cod_ncm", length = 10)
    private String codNcm;

    @Column(name = "ex_ncm", length = 2)
    private String exNcm;

    @Builder.Default
    @Column(name = "aliquota_ipi", precision = 5, scale = 2)
    private BigDecimal aliquotaIpi = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "cod_trib_ipi")
    private Integer codTribIpi = 1;

    @Column(name = "is_ipi_dife")
    private Boolean isIpiDife;

    @Builder.Default
    @Column(name = "cod_origem")
    private Integer codOrigem = 1;

    @Builder.Default
    @Column(name = "cod_trib_icm")
    private Integer codTribIcm = 1;

    @Builder.Default
    @Column(name = "cod_trib_iss")
    private Integer codTribIss = 1;

    @Builder.Default
    @Column(name = "aliquota_iss", precision = 5, scale = 2)
    private BigDecimal aliquotaIss = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "lote_mulven", precision = 11, scale = 4)
    private BigDecimal loteMulven = BigDecimal.ONE;

    @Builder.Default
    @Column(name = "peso_liquido", precision = 11, scale = 5)
    private BigDecimal pesoLiquido = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "peso_bruto", precision = 11, scale = 5)
    private BigDecimal pesoBruto = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "comprim", precision = 14, scale = 8)
    private BigDecimal comprim = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "largura", precision = 14, scale = 8)
    private BigDecimal largura = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "altura", precision = 14, scale = 8)
    private BigDecimal altura = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "volume", precision = 14, scale = 5)
    private BigDecimal volume = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "per_rest_icms", precision = 5, scale = 2)
    private BigDecimal perRestIcms = BigDecimal.ZERO;

    @Column(name = "niv_rest_icms", length = 1)
    private String nivRestIcms;

    @Builder.Default
    @Column(name = "quant_pacote", precision = 11, scale = 4)
    private BigDecimal quantPacote = BigDecimal.ZERO;

    @Column(name = "cod_localiz", length = 20)
    private String codLocaliz;

    @Column(name = "dt_liberac")
    private OffsetDateTime dtLiberac;

    @Column(name = "dt_obsol")
    private OffsetDateTime dtObsol;

    @Column(name = "usuario_obsol", length = 12)
    private String usuarioObsol;

    @Column(name = "tipo_fin_ent_id")
    private Integer tipoFinEntId;

    @Column(name = "tipo_fin_sai_id")
    private Integer tipoFinSaiId;

    @Column(name = "narrativa", length = 2000)
    private String narrativa;

    @Column(name = "lote_econ", precision = 11, scale = 4)
    private BigDecimal loteEcon;

    @Column(name = "lote_min_vda", precision = 11, scale = 4)
    private BigDecimal loteMinVda;

    @Column(name = "lote_min_cpa", precision = 11, scale = 4)
    private BigDecimal loteMinCpa;

    @Column(name = "origem", length = 40)
    private String origem;

    @Column(name = "tempo_ressup")
    private Integer tempoRessup;

    @Builder.Default
    @Column(name = "prazo_entrega")
    private Integer prazoEntrega = 0;

    @Column(name = "situacao", length = 20)
    private String situacao;

    @Builder.Default
    @Column(name = "is_lib_compra", nullable = false)
    private Boolean isLibCompra = true;

    @Builder.Default
    @Column(name = "is_lib_venda", nullable = false)
    private Boolean isLibVenda = true;

    @Builder.Default
    @Column(name = "is_lib_producao", nullable = false)
    private Boolean isLibProducao = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private OffsetDateTime createdAt;

    @Column(name = "created_by")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer createdBy;

    @UpdateTimestamp
    @Column(name = "updated_at")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private OffsetDateTime updatedAt;

    @Column(name = "updated_by")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer updatedBy;

    @Column(name = "deleted_at")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private OffsetDateTime deletedAt;

    @Column(name = "deleted_by")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer deletedBy;

    @Column(name = "archived_at")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private OffsetDateTime archivedAt;

    @Column(name = "archived_by")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer archivedBy;
}
