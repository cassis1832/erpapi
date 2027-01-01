package com.arkhos.erpapi.item;

import com.arkhos.erpapi.models.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;

@Service
@Transactional
public class ItemService {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    public ItemService(ItemRepository itemRepository, ItemMapper itemMapper) {
        this.itemRepository = itemRepository;
        this.itemMapper = itemMapper;
    }

    @Transactional(readOnly = true)
    public Page<ItemResponse> listar(String busca, Pageable pageable) {
        if (busca == null || busca.isBlank()) {
            return itemRepository.findAll(pageable).map(itemMapper::paraResposta);
        }
        String termo = busca.trim();
        return itemRepository.findByCodItemContainingIgnoreCaseOrDescricaoContainingIgnoreCase(
                termo, termo, pageable).map(itemMapper::paraResposta);
    }

    @Transactional(readOnly = true)
    public ItemResponse buscar(Integer id) {
        return itemRepository.findById(id)
                .map(itemMapper::paraResposta)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item não encontrado"));
    }

    public ItemResponse criar(ItemRequest request, Integer usuarioId) {
        if (itemRepository.existsByCodItemIgnoreCase(request.getCodItem().trim())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe um item com este código");
        }
        Item item = itemMapper.paraEntidade(request);
        item.setCodItem(item.getCodItem().trim());
        item.setCreatedBy(usuarioId);
        item.setUpdatedBy(usuarioId);
        return itemMapper.paraResposta(itemRepository.save(item));
    }

    public ItemResponse atualizar(Integer id, ItemRequest dados, Integer usuarioId) {
        Item atual = obterEntidade(id);
        String codigo = dados.getCodItem().trim();
        if (itemRepository.existsByCodItemIgnoreCaseAndIdNot(codigo, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe um item com este código");
        }

        itemMapper.atualizar(dados, atual);
        atual.setCodItem(codigo);
        atual.setUpdatedBy(usuarioId);
        return itemMapper.paraResposta(itemRepository.save(atual));
    }

    private Item obterEntidade(Integer id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item nao encontrado"));
    }

    public void excluir(Integer id, Integer usuarioId) {
        Item item = obterEntidade(id);
        item.setDeletedAt(OffsetDateTime.now());
        item.setDeletedBy(usuarioId);
        itemRepository.save(item);
    }
}
