package br.com.alura.comex.model;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "usuarios")
public class Usuario implements UserDetails{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String senha;

    @Override
    public String getPassword() {
        return this.senha; // Retorna o campo 'senha'
    }

    @Override
    public String getUsername() {
        return this.email; // Usamos o email como username
    }
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Se você não usa perfis/roles, pode retornar uma lista vazia.
        return Collections.emptyList();
    }

    // Métodos abaixo podem retornar 'true' por padrão para um usuário ativo.
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
    public boolean isPresent() {
        return true;
    }

}