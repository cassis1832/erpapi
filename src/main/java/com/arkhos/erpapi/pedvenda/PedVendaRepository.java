package com.arkhos.erpapi.pedvenda;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PedVendaRepository extends JpaRepository<PedVenda, Integer> {

    @Query(value = """
            select p.nr_pedido as "nrPedido",
                   p.descricao as "descricao",
                   p.tp_pedido as "tpPedido",
                   e.nome_entd as "nomeEntd",
                   p.vl_tot_ped as "vlTotPed"
              from public.ped_venda p
              join public.entidade e on e.id = p.entidade_id
             where p.deleted_at is null
               and (:busca is null
                    or cast(p.nr_pedido as varchar) ilike concat('%', :busca, '%')
                    or coalesce(p.descricao, '') ilike concat('%', :busca, '%'))
            """,
            countQuery = """
                    select count(*)
                      from public.ped_venda p
                      join public.entidade e on e.id = p.entidade_id
                     where p.deleted_at is null
                       and (:busca is null
                            or cast(p.nr_pedido as varchar) ilike concat('%', :busca, '%')
                            or coalesce(p.descricao, '') ilike concat('%', :busca, '%'))
                    """,
            nativeQuery = true)
    Page<PedVendaResumo> listarResumo(@Param("busca") String busca, Pageable pageable);
}
