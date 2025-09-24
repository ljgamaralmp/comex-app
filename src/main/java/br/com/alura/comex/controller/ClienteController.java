// Localização: src/main/java/br/com/alura/comex/controller/ClienteController.java
package br.com.alura.comex.controller;

import br.com.alura.comex.controller.dto.ClienteUsuarioRequest;
import br.com.alura.comex.model.Cliente;
import br.com.alura.comex.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody @Valid ClienteUsuarioRequest request, UriComponentsBuilder uriBuilder) {
        try {
            Cliente clienteSalvo = clienteService.cadastrar(request);
            URI uri = uriBuilder.path("/api/clientes/{id}").buildAndExpand(clienteSalvo.getId()).toUri();
            return ResponseEntity.created(uri).body(clienteSalvo);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}