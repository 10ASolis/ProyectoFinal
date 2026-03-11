package com.example.ProyectoFinal.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.ProyectoFinal.model.Rol;
import com.example.ProyectoFinal.model.Usuario;
import com.example.ProyectoFinal.repository.UsuarioRepository;
import com.example.ProyectoFinal.service.UsuarioService;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository repo;
    @SuppressWarnings("unused")
    private final UsuarioService service;
    private final PasswordEncoder encoder;

    public DataInitializer(UsuarioRepository repo, UsuarioService service, PasswordEncoder encoder) {
        this.repo = repo;
        this.service = service;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        upsertUser("admin", "admin123", Rol.ADMIN);
        upsertUser("user", "user123", Rol.EMPLEADO);
    }

    private void upsertUser(String username, String rawPass, Rol rol) {
    Usuario u = repo.findByUsername(username).orElse(null);


    String encoded = encoder.encode(rawPass);
    if (!encoded.startsWith("{")) {
        encoded = "{bcrypt}" + encoded;
    }

    if (u == null) {
        Usuario nuevo = new Usuario();
        nuevo.setUsername(username);
        nuevo.setPassword(encoded);
        nuevo.setRol(rol);
        nuevo.setEnabled(true);
        repo.save(nuevo);
        return;
    }

    u.setPassword(encoded);
    u.setRol(rol);
    u.setEnabled(true);
    repo.save(u);
    }
}
