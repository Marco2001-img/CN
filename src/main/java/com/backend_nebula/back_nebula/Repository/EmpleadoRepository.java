package com.backend_nebula.back_nebula.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend_nebula.back_nebula.Entity.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
     Optional<Empleado> findByCorreoEmpleado(String correoEmpleado);
}
