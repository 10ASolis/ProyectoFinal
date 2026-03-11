package com.example.ProyectoFinal.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.ProyectoFinal.model.Rol;
import com.example.ProyectoFinal.model.Usuario;
import com.example.ProyectoFinal.repository.UsuarioRepository;


@Service
public class UsuarioService {
    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public List<Usuario> listar(){
        return repo.findAll();
    }

    public void crearUsuario(String username, String password, Rol rol){
        if (repo.existsByUsername(username)){
            Usuario existente = repo.findByUsername(username).orElse(null);
            if(!existente.isEnabled()){
                existente.setEnabled(true);
                existente.setRol(rol);
                repo.save(existente);
                return;
            }
            throw new IllegalArgumentException("El username ya existe!");
        }
        Usuario u = new Usuario();
        u.setUsername(username);
        u.setPassword(encoder.encode(password));
        u.setRol(rol);
        u.setEnabled(true);
        repo.save(u);
    }
    
    public void actualizarUsuario(Long id, Rol rol, boolean enabled) {
        Usuario usuario = repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Username no encontrado"));
        usuario.setRol(rol);
        usuario.setEnabled(enabled);
        repo.save(usuario);
    }

    public Usuario buscarPorId(Long id) {
    return repo.findById(id)
        .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public Usuario buscarPorUsername(String username){
        return repo.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public void desactivar(String username) {
        Usuario usuario = repo.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuario.setEnabled(false);
        repo.save(usuario);
    }
    
    public void cambiarPassword(String username, String actual, String nueva, String confirmar){
        Usuario usuario = repo.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        if (!encoder.matches(actual, usuario.getPassword())) {
            throw new IllegalArgumentException("La contraseña actual es incorrecta");
        }
        if (!nueva.equals(confirmar)) {
            throw new IllegalArgumentException("Las contraseñas no coinciden");
        }
        String nuevoHash = encoder.encode(nueva);
        usuario.setPassword(nuevoHash);
        repo.save(usuario);
    }
}
