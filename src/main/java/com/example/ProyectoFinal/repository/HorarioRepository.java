package com.example.ProyectoFinal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ProyectoFinal.model.Horario;
import java.util.Optional;

public interface HorarioRepository extends JpaRepository<Horario, Long> {
    Optional<Horario> findByEmpleadoCedula(String cedula);
}
