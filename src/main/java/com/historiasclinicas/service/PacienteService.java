package com.historiasclinicas.service;

import com.historiasclinicas.model.Paciente;
import com.historiasclinicas.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

// Servicio encargado de gestionar la lógica del módulo de pacientes.
@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    // Constructor para la inyección de dependencias.
    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    // Consulta todos los pacientes registrados.
    public List<Paciente> listarPacientes() {
        return pacienteRepository.findAll();
    }

    // Guarda la información de un paciente.
    public Paciente guardarPaciente(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    // Elimina un paciente mediante su identificador.
    public void eliminarPaciente(Long id) {
        pacienteRepository.deleteById(id);
    }
}
