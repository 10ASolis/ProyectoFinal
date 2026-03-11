package com.example.ProyectoFinal.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ProyectoFinal.model.Empleado;
import com.example.ProyectoFinal.repository.EmpleadoRepository;

@Service
public class EmpleadoService {

    private final EmpleadoRepository repo;

    public EmpleadoService(EmpleadoRepository repo) {
        this.repo = repo;
    }

    public List<Empleado> listar(){
        return repo.findAll();
    }

    public Empleado crear(Empleado e){
        return repo.save(e);
    }

    public Empleado buscarPorCedula(String cedula){
    return repo.findById(cedula)
            .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
    }

    public Empleado buscarPorEmail(String email) {
    return repo.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
    }
    
    public void desactivar(String cedula) {
        Empleado empleado = repo.findById(cedula)
            .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
        empleado.setEnabled(false);
        repo.save(empleado);
    }
}
