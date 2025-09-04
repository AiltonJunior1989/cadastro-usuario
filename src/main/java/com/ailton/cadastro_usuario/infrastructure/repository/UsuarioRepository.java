package com.ailton.cadastro_usuario.infrastructure.repository;

import com.ailton.cadastro_usuario.infrastructure.entitys.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//Esta classe fornece os métodos prontos para acesso ao banco de dados
// nome da tabela - Usuario e o tipo do campo ID que é um Integer
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // Método criado para buscar no banco de dados se já possui usuário cadastrado.
    boolean existsByEmail(String email);
    //Email do findByEmail deve ser como está escrito na entity
    Optional<Usuario> findByEmail(String email);
    //Optional te obriga a criar uma excessão caso o email não exista

    //Anotação de caso houver erro não é deletado o email
    @Transactional
    void deleteByEmail(String email);
}
