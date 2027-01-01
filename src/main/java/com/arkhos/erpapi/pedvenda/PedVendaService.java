package com.arkhos.erpapi.pedvenda;

import com.arkhos.erpapi.models.PedVenda;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;

@Service
@Transactional
public class PedVendaService {

    private final PedVendaRepository repository;
    private final PedVendaMapper mapper;

    public PedVendaService(PedVendaRepository repository, PedVendaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public Page<PedVendaResumo> listar(String busca, Pageable pageable) {
        String termo = busca == null || busca.isBlank() ? null : busca.trim();
        return repository.listarResumo(termo, pageable);
    }

    @Transactional(readOnly = true)
    public PedVendaResponse buscar(Integer id) {
        return repository.findById(id)
                .map(mapper::paraResposta)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido de venda não encontrado"));
    }

    public PedVendaResponse criar(PedVendaRequest request, Integer usuarioId) {
        PedVenda pedido = mapper.paraEntidade(request);
        pedido.setCreatedAt(OffsetDateTime.now());
        pedido.setCreatedBy(usuarioId);
        pedido.setUpdatedBy(usuarioId);
        return mapper.paraResposta(repository.save(pedido));
    }

    public PedVendaResponse atualizar(Integer id, PedVendaRequest dados, Integer usuarioId) {
        PedVenda atual = obterEntidade(id);
        mapper.atualizar(dados, atual);
        atual.setUpdatedAt(OffsetDateTime.now());
        atual.setUpdatedBy(usuarioId);
        return mapper.paraResposta(repository.save(atual));
    }

    private PedVenda obterEntidade(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido de venda nao encontrado"));
    }

    public void excluir(Integer id, Integer usuarioId) {
        PedVenda pedido = obterEntidade(id);
        pedido.setDeletedAt(OffsetDateTime.now());
        pedido.setDeletedBy(usuarioId);
        repository.save(pedido);
    }
}
