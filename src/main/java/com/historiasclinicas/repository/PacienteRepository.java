package com.historiasclinicas.repository;

import com.historiasclinicas.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

// Repositorio encargado del acceso a los datos de pacientes.
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    // Hereda las operaciones de registro, consulta,
    // actualización y eliminación de pacientes.

}
