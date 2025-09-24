// Localização: src/main/java/br/com/alura/comex/service/ClienteService.java
package br.com.alura.comex.service;

import br.com.alura.comex.controller.dto.ClienteUsuarioRequest;
import br.com.alura.comex.model.Cliente;
import br.com.alura.comex.model.Usuario;
import br.com.alura.comex.repository.ClienteRepository;
import br.com.alura.comex.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional // Garante que a operação inteira seja uma única transação
    public Cliente cadastrar(ClienteUsuarioRequest request) {
        // 1. Verifica se o email já está em uso
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("O email informado já está em uso.");
        }

        // 2. Cria e configura o novo usuário
        Usuario novoUsuario = new Usuario();
        novoUsuario.setEmail(request.getEmail());
        novoUsuario.setSenha(passwordEncoder.encode(request.getSenha())); // Criptografa a senha!

        // 3. Cria e configura o novo cliente
        Cliente novoCliente = new Cliente();
        novoCliente.setNome(request.getNomeCliente());

        // 4. Associa o usuário ao cliente
        novoCliente.setUsuario(novoUsuario);

        // 5. Salva o cliente (e o usuário, graças ao CascadeType.ALL)
        return clienteRepository.save(novoCliente);
    }
}