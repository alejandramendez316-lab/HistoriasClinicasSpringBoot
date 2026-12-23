package com.historiasclinicas.controller;

import com.historiasclinicas.model.Paciente;
import com.historiasclinicas.service.PacienteService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

// Controlador encargado de gestionar las solicitudes web.
@Controller
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService pacienteService;

    // Constructor para la inyección de dependencias.
    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    // Muestra la lista de pacientes registrados.
    @GetMapping
    public String listarPacientes(Model model) {
        model.addAttribute("pacientes",
                pacienteService.listarPacientes());
        return "pacientes";
    }

    // Muestra el formulario de registro.
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("paciente", new Paciente());
        return "formulario";
    }

    // Guarda los datos ingresados en el formulario.
   @PostMapping("/guardar")
public String guardarPaciente(
        @Valid @ModelAttribute("paciente") Paciente paciente,
        BindingResult resultado) {

    if (resultado.hasErrors()) {
        return "formulario";
    }

    pacienteService.guardarPaciente(paciente);
    return "redirect:/pacientes";
}

    // Elimina un paciente mediante su identificador.
    @PostMapping("/eliminar/{id}")
    public String eliminarPaciente(@PathVariable Long id) {
        pacienteService.eliminarPaciente(id);
        return "redirect:/pacientes";
    }
}
