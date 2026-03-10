package com.example.empleados.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.empleados.model.Empleado;
import com.example.empleados.repository.EmpleadoRepository;

@Service
public class EmpleadoService {

    private final EmpleadoRepository repo;

    public EmpleadoService(EmpleadoRepository repo) {
        this.repo = repo;
    }

    public List<Empleado> listar(){
        return repo.findAll();
    }

        public Empleado crear(Empleado e) {
        if (repo.existsByCedula(e.getCedula())) {
            throw new IllegalArgumentException("La cédula ya existe");
        }
        return repo.save(e);
    }
    
}
