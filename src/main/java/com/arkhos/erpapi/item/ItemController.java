package com.arkhos.erpapi.item;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/itens")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public Page<ItemResponse> listar(@RequestParam(required = false) String busca, Pageable pageable) {
        return itemService.listar(busca, pageable);
    }

    @GetMapping("/{id}")
    public ItemResponse buscar(@PathVariable Integer id) {
        return itemService.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ItemResponse criar(@Valid @RequestBody ItemRequest item, @AuthenticationPrincipal Jwt jwt) {
        return itemService.criar(item, usuarioId(jwt));
    }

    @PutMapping("/{id}")
    public ItemResponse atualizar(@PathVariable Integer id, @Valid @RequestBody ItemRequest item,
                          @AuthenticationPrincipal Jwt jwt) {
        return itemService.atualizar(id, item, usuarioId(jwt));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Integer id, @AuthenticationPrincipal Jwt jwt) {
        itemService.excluir(id, usuarioId(jwt));
    }

    private Integer usuarioId(Jwt jwt) {
        Object claim = jwt == null ? null : jwt.getClaim("user_id");
        if (claim instanceof Number number) {
            long userId = number.longValue();
            if (userId > 0 && userId <= Integer.MAX_VALUE) {
                return (int) userId;
            }
        }
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token sem ID numérico de usuário");
    }
}
