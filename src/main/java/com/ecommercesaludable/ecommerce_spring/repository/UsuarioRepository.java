package com.ecommercesaludable.ecommerce_spring.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ecommercesaludable.ecommerce_spring.model.Usuario;

/**
 * Repositorio para operaciones CRUD de usuarios
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por su email
     */
    Optional<Usuario> findByEmail(String email);

    /**
     * Verifica si existe un usuario con ese email
     */
    boolean existsByEmail(String email);

    /**
     * Busca un usuario por email y contraseña (para login)
     */
    @Query("SELECT u FROM Usuario u WHERE u.email = :email AND u.password = :password AND u.activo = true")
    Optional<Usuario> findByEmailAndPassword(@Param("email") String email, @Param("password") String password);
}
