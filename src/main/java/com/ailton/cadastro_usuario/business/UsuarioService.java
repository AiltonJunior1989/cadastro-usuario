package com.ailton.cadastro_usuario.business;

import com.ailton.cadastro_usuario.infrastructure.entitys.Usuario;
import com.ailton.cadastro_usuario.infrastructure.exceptions.BadRequest;
import com.ailton.cadastro_usuario.infrastructure.exceptions.UnprocessableEntity;
import com.ailton.cadastro_usuario.infrastructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;


// para usar os métodos de salvar, buscar, deletar e atualizar utiliza-se
// Repository, para usar o repository deve-se injetar o repository dentro
// da classe service, pode-se usar 3 formas diferentes, @Autowired do spring
// RequiredArgsConstructor dp lombok, ou fazer o construtor na mão.
//
@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void salvarUsuario(Usuario usuario) {

        if(usuario.getNome().isEmpty() || usuario.getEmail().isEmpty()) {
            throw new UnprocessableEntity("Preencha todos os campos!!!");
        }

        if(usuario.getNome().length() < 8) {
            throw new UnprocessableEntity("Seu nome tem que ter mais de 8 caracteres.");
        }

        // Verifica no banco de dados se já possui usuário com o mesmo email.
        if (repository.existsByEmail(usuario.getEmail())) {
            throw new BadRequest("Email já está cadastrado!");
        }

        //saveAndFlush - salva e fecha a conexão com o banco de dados
        repository.saveAndFlush(usuario);
    }
    public List<Usuario> buscarTodosUsuarios() {
        return repository.findAll();
    }

    public Usuario buscarUsuarioPorEmail(String email){
        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email não encontrado")
        );
    }

    public void deletarUsuarioPorEmail(String email){
        repository.deleteByEmail(email);
    }

    public void atualizarUsuarioPorId(Integer id, Usuario usuario){
        Usuario usuarioEntity = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuário não encontrado")
        );
        Usuario usuarioAtualizado = Usuario.builder()
                .email(usuario.getEmail() != null ?
                        usuario.getEmail() : usuarioEntity.getEmail())
                .nome(usuario.getNome() != null ?
                        usuario.getNome() : usuarioEntity.getNome())
                .id(usuarioEntity.getId())
                .build();
        repository.saveAndFlush(usuarioAtualizado);
    }

}
