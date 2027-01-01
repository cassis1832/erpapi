package com.arkhos.erpapi.security;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;

@Entity
@Table(name = "usuario", schema = "public")
@SQLRestriction("deleted_by IS NULL") // Opcional: filtra registros excluídos automaticamente nas consultas
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Integer id;

    @Column(name = "filial_id")
    private Integer filialId;

    @Column(name = "nome", length = 60, nullable = false)
    private String nome;

    @Column(name = "email", length = 60, nullable = false)
    private String email;

    @Column(name = "senha", length = 400)
    private String senha;

    @Column(name = "roles", length = 200)
    private String roles;

    @Column(name = "dt_inicio")
    private OffsetDateTime dtInicio;

    @Column(name = "dt_termino")
    private OffsetDateTime dtTermino;

    @Column(name = "dt_ult_login")
    private OffsetDateTime dtUltLogin;

    @Column(name = "nova_senha", length = 400)
    private String novaSenha;

    @Column(name = "cod_recup", length = 10)
    private String codRecup;

    @Column(name = "dt_recup")
    private OffsetDateTime dtRecup;

    @Column(name = "dt_alt_senha")
    private OffsetDateTime dtAltSenha;

    @Column(name = "situacao", length = 20)
    private String situacao;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "created_by")
    private Integer createdBy;

    @UpdateTimestamp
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
