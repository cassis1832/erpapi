package com.arkhos.erpapi.item;

import com.arkhos.erpapi.models.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Integer> {

    boolean existsByCodItemIgnoreCase(String codItem);

    boolean existsByCodItemIgnoreCaseAndIdNot(String codItem, Integer id);

    Page<Item> findByCodItemContainingIgnoreCaseOrDescricaoContainingIgnoreCase(
            String codItem, String descricao, Pageable pageable);
}
