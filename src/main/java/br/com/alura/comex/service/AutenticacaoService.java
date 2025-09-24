package br.com.alura.comex.service;

import br.com.alura.comex.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AutenticacaoService implements UserDetailsService {

     //A dependência agora é 'final' para garantir que não será alterada após a construção.
    private final UsuarioRepository usuarioRepository;

    //O construtor recebe a dependência. O Spring irá "injetá-la" aqui.
    //O @Autowired aqui é opcional se a classe tiver apenas um construtor.
    public AutenticacaoService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Busca o usuário pelo email
        
        return usuarioRepository.findByEmail(username)
                // Se não encontrar, lança a exceção que o Spring Security espera
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + username));
    }
}