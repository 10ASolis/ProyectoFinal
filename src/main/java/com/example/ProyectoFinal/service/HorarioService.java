package com.example.ProyectoFinal.service; 

import java.util.List;

import org.springframework.stereotype.Service; 

import com.example.ProyectoFinal.model.Horario;
 import com.example.ProyectoFinal.repository.HorarioRepository; 

@Service
public class HorarioService { 
    private final HorarioRepository repo; 
    public HorarioService(HorarioRepository repo) { 
        this.repo = repo; 
    } 
    
    public List<Horario> listar(){ 
        return repo.findAll(); 
    } 
    public Horario crear(Horario h){ 
        return repo.save(h); 
    } 

}