package com.financial.auth.repository;

import com.financial.auth.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String> {

    @Query("SELECT u FROM Usuario u WHERE u.email = :email")
    Optional<Usuario> findByEmail(@Param("email") String email);

    @Query("SELECT u FROM Usuario u WHERE u.rfc = :rfc")
    Optional<Usuario> findByRfc(@Param("rfc") String rfc);

    @Query("SELECT u FROM Usuario u WHERE u.activo = true")
    List<Usuario> findAllActive();
}
