package com.example.ProyectoFinal.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ProyectoFinal.model.Empleado;


public interface EmpleadoRepository extends JpaRepository<Empleado, String> {
    Optional<Empleado> findByCedula(String cedula);
    Optional<Empleado> findByEmail(String email);
}

