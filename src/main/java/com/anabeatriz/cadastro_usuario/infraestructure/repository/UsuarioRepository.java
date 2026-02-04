package com.anabeatriz.cadastro_usuario.infraestructure.repository;

import com.anabeatriz.cadastro_usuario.infraestructure.entitys.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByEmail(String email);

    Optional<Usuario> findById(Integer id);

    @Transactional // se houver qualquer erro,o usuario não será deletado
    void deleteByEmail(String email);
}
