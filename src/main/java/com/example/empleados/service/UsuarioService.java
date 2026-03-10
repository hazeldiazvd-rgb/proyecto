package com.example.empleados.service;

import com.example.empleados.model.Rol;
import com.example.empleados.model.Usuario;
import com.example.empleados.repository.UsuarioRepository;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UsuarioService {
    
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder encoder) {
        this.usuarioRepository = usuarioRepository;
        this.encoder = encoder;
    }

    
    public List<Usuario> listar(){
        return usuarioRepository.findAll();
    }


    public void crearUsuario(String username, String password, Rol rol){
        if (usuarioRepository.existsByUsername(username)){
            throw new IllegalArgumentException("El username ya existe!");
        }
        Usuario u = new Usuario();
        u.setUsername(username);
        u.setPassword(password);
        u.setRol(rol);
        u.setEnabled(true);
        usuarioRepository.save(u);
    }
}

    