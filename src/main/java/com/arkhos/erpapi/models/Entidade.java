package com.arkhos.erpapi.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "entidade", schema = "public")
public class Entidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Integer id;

    @Column(name = "nome_entd", nullable = false, length = 20)
    private String nomeEntd;

    @Builder.Default
    @Column(name = "is_cliente", nullable = false)
    private Boolean isCliente = false;

    @Builder.Default
    @Column(name = "is_fornec", nullable = false)
    private Boolean isFornec = false;

    @Builder.Default
    @Column(name = "is_transp", nullable = false)
    private Boolean isTransp = false;

    @Column(name = "razao_social", nullable = false, length = 80)
    private String razaoSocial;

    @Builder.Default
    @Column(name = "tp_pessoa", nullable = false, length = 1)
    private String tpPessoa = "J";

    @Column(name = "cgc", length = 19)
    private String cgc;

    @Column(name = "rg", length = 19)
    private String rg;

    @Column(name = "contato", length = 45)
    private String contato;

    @Column(name = "email", length = 40)
    private String email;

    @Column(name = "telefone", length = 20)
    private String telefone;

    @Column(name = "inscr_estadual", length = 19)
    private String inscrEstadual;

    @Column(name = "inscr_municipal", length = 19)
    private String inscrMunicipal;

    @Column(name = "endereco_id")
    private Integer enderecoId;

    @Column(name = "endereco_cob_id")
    private Integer enderecoCobId;

    @Builder.Default
    @Column(name = "ind_pagto")
    private Integer indPagto = 0;

    @Builder.Default
    @Column(name = "venc_feriado")
    private Integer vencFeriado = 1;

    @Builder.Default
    @Column(name = "venc_domingo")
    private Integer vencDomingo = 1;

    @Builder.Default
    @Column(name = "ven_sabado")
    private Integer venSabado = 1;

    @Column(name = "home_page", length = 40)
    private String homePage;

    @Builder.Default
    @Column(name = "is_nf_eletro", nullable = false)
    private Boolean isNfEletro = false;

    @Column(name = "cod_cond_pag", length = 10)
    private String codCondPag;

    @Column(name = "nat_oper_sai", length = 6)
    private String natOperSai;

    @Column(name = "nat_oper_ent", length = 6)
    private String natOperEnt;

    @Builder.Default
    @Column(name = "cod_mensagem")
    private Integer codMensagem = 0;

    @Builder.Default
    @Column(name = "tipo_fin_id_sai")
    private Integer tipoFinIdSai = 0;

    @Builder.Default
    @Column(name = "tipo_fin_id_ent")
    private Integer tipoFinIdEnt = 0;

    @Column(name = "setor", length = 40)
    private String setor;

    @Column(name = "segmento", length = 40)
    private String segmento;

    @Column(name = "ramo", length = 40)
    private String ramo;

    @Column(name = "obs_entrega", length = 2000)
    private String obsEntrega;

    @Column(name = "observacoes", length = 2000)
    private String observacoes;

    @Column(name = "situacao", length = 20)
    private String situacao;

    @Column(name = "obs_endereco", length = 100)
    private String obsEndereco;

    @Builder.Default
    @Column(name = "is_lib_compra", nullable = false)
    private Boolean isLibCompra = true;

    @Builder.Default
    @Column(name = "is_lib_venda", nullable = false)
    private Boolean isLibVenda = true;

    @Builder.Default
    @Column(name = "is_lib_pagto", nullable = false)
    private Boolean isLibPagto = true;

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

    @Column(name = "archived_by")
    private Integer archivedBy;

    @Column(name = "archived_at")
    private OffsetDateTime archivedAt;
}
