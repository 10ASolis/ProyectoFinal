package com.example.ProyectoFinal.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ProyectoFinal.model.Puesto;
import java.util.Optional;

public interface PuestoRepository extends JpaRepository<Puesto, Long> {
    Optional<Puesto> findByPuesto(String puesto);
}
