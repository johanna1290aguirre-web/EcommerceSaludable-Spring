package com.ecommercesaludable.ecommerce_spring.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommercesaludable.ecommerce_spring.model.Usuario;
import com.ecommercesaludable.ecommerce_spring.repository.UsuarioRepository;

/**
 * Capa de servicio para la lógica de negocio de usuarios
 */
@Service
@Transactional
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Valida las credenciales de un usuario
     */
    public Usuario validarUsuario(String email, String password) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmailAndPassword(email, password);
        return usuarioOpt.orElse(null);
    }

    /**
     * Busca un usuario por su email
     */
    public Usuario buscarPorEmail(String email) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);
        return usuarioOpt.orElse(null);
    }

    /**
     * Registra un nuevo usuario
     */
    public Usuario registrarUsuario(Usuario usuario) {
        // Verificar si ya existe un usuario con ese email
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            return null; // El email ya está registrado
        }
        
        // Asegurar valores por defecto
        usuario.setActivo(true);
        usuario.setRol("cliente");
        
        return usuarioRepository.save(usuario);
    }

    /**
     * Actualiza los datos de un usuario
     */
    public Usuario actualizar(Long id, Usuario usuario) {
        Usuario existente = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
        
        existente.setNombre(usuario.getNombre());
        existente.setTelefono(usuario.getTelefono());
        
        return usuarioRepository.save(existente);
    }

    /**
     * Cambia la contraseña de un usuario
     */
    public boolean cambiarPassword(Long id, String passwordActual, String nuevaPassword) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        // Verificar contraseña actual
        if (!usuario.getPassword().equals(passwordActual)) {
            return false;
        }
        
        usuario.setPassword(nuevaPassword);
        usuarioRepository.save(usuario);
        return true;
    }
}
