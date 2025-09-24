// Localização: src/main/java/br/com/alura/comex/controller/dto/ClienteUsuarioRequest.java
package br.com.alura.comex.controller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ClienteUsuarioRequest {

    // Dados do Cliente
    @NotBlank
    private String nomeCliente;

    // Dados do Usuário
    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min = 6, message = "A senha deve ter no mínimo 6 caracteres")
    private String senha;

}