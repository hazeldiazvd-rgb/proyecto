package com.example.empleados.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.empleados.model.Rol;
import com.example.empleados.service.UsuarioService;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.listar());
        return "usuarios";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioCreacion(Model model) {
        model.addAttribute("roles", Rol.values());
        return "usuario-form";
    }

    @PostMapping("/nuevo")
    public String crear(@RequestParam String username,
                        @RequestParam String password,
                        @RequestParam Rol rol,
                        Model model) {
        try {
            usuarioService.crearUsuario(username, password, rol);
            return "redirect:/usuarios";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("roles", Rol.values());
            return "usuario-form";
        }

    }
    
}
