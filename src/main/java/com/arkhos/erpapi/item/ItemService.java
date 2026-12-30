package com.arkhos.erpapi.item;

import com.arkhos.erpapi.models.Item;
import org.springframework.beans.BeanUtils;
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

    private static final String[] AUDIT_FIELDS = {
            "id", "createdAt", "createdBy", "updatedAt", "updatedBy",
            "deletedAt", "deletedBy", "archivedAt", "archivedBy"
    };

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Transactional(readOnly = true)
    public Page<Item> listar(String busca, Pageable pageable) {
        if (busca == null || busca.isBlank()) {
            return itemRepository.findAll(pageable);
        }
        String termo = busca.trim();
        return itemRepository.findByCodItemContainingIgnoreCaseOrDescricaoContainingIgnoreCase(
                termo, termo, pageable);
    }

    @Transactional(readOnly = true)
    public Item buscar(Integer id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item não encontrado"));
    }

    public Item criar(Item item, Integer usuarioId) {
        if (itemRepository.existsByCodItemIgnoreCase(item.getCodItem().trim())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe um item com este código");
        }
        item.setId(null);
        item.setCodItem(item.getCodItem().trim());
        item.setCreatedBy(usuarioId);
        item.setUpdatedBy(usuarioId);
        return itemRepository.save(item);
    }

    public Item atualizar(Integer id, Item dados, Integer usuarioId) {
        Item atual = buscar(id);
        String codigo = dados.getCodItem().trim();
        if (itemRepository.existsByCodItemIgnoreCaseAndIdNot(codigo, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe um item com este código");
        }

        BeanUtils.copyProperties(dados, atual, AUDIT_FIELDS);
        atual.setCodItem(codigo);
        atual.setUpdatedBy(usuarioId);
        return itemRepository.save(atual);
    }

    public void excluir(Integer id, Integer usuarioId) {
        Item item = buscar(id);
        item.setDeletedAt(OffsetDateTime.now());
        item.setDeletedBy(usuarioId);
        itemRepository.save(item);
    }
}
