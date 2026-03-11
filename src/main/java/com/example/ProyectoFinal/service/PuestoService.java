package com.example.ProyectoFinal.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ProyectoFinal.model.Puesto;
import com.example.ProyectoFinal.repository.PuestoRepository;

@Service
public class PuestoService {
    private final PuestoRepository repo;

    public PuestoService(PuestoRepository repo) {
        this.repo = repo;
    }

    public List<Puesto> listar(){
        return repo.findAll();
    }

    public Puesto crear(Puesto p){
        return repo.save(p);
    }

    public Puesto buscarPorId(Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Puesto no encontrado"));
    }
}
    