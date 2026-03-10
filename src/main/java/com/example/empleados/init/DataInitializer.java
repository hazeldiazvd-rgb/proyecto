package com.example.empleados.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.empleados.model.Rol;
import com.example.empleados.model.Usuario;
import com.example.empleados.repository.UsuarioRepository;
import com.example.empleados.service.UsuarioService;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioService service;
    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    public DataInitializer(UsuarioRepository repo, UsuarioService service, PasswordEncoder encoder) {
        this.repo = repo;
        this.service = service;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {

        upsertUser("admin", "admin123", Rol.ADMIN);
        upsertUser("user", "user123", Rol.USER);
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

    // Reescribe siempre para eliminar basura anterior
    u.setPassword(encoded);
    u.setRol(rol);
    u.setEnabled(true);
    repo.save(u);
}
}