package com.arkhos.erpapi.pedvenda;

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
@RequestMapping("/api/pedidos-venda")
public class PedVendaController {

    private final PedVendaService service;

    public PedVendaController(PedVendaService service) {
        this.service = service;
    }

    @GetMapping
    public Page<PedVendaResumo> listar(@RequestParam(required = false) String busca, Pageable pageable) {
        return service.listar(busca, pageable);
    }

    @GetMapping("/{id}")
    public PedVendaResponse buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedVendaResponse criar(@Valid @RequestBody PedVendaRequest dados, @AuthenticationPrincipal Jwt jwt) {
        return service.criar(dados, usuarioId(jwt));
    }

    @PutMapping("/{id}")
    public PedVendaResponse atualizar(@PathVariable Integer id, @Valid @RequestBody PedVendaRequest dados,
                              @AuthenticationPrincipal Jwt jwt) {
        return service.atualizar(id, dados, usuarioId(jwt));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Integer id, @AuthenticationPrincipal Jwt jwt) {
        service.excluir(id, usuarioId(jwt));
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
