package com.example.controllers;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.entities.Email;
import com.example.entities.Estudiante;
import com.example.entities.Telefono;
import com.example.services.EstudianteService;
import com.example.services.FacultadService;

@Controller
@RequestMapping("/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    @Autowired
    public EstudianteController(EstudianteService estudianteService) {

        this.estudianteService = estudianteService;

    }

    @Autowired
    private FacultadService facultadService;

    @GetMapping
    public String listarEstudiantes (Model model) {

        model.addAttribute("estudiantes", estudianteService.obtenerTodos());

        return "lista-estudiantes";

    }

    @GetMapping("/nuevo")
    public String mostrarFormularioAlta(Model model) {

        Estudiante estudiante = new Estudiante();

        // Inicializa con 2 correos y 2 teléfonos vacíos
        estudiante.setEmails(Arrays.asList(new Email(), new Email()));

        estudiante.setTelefonos(Arrays.asList(new Telefono(), new Telefono()));

        model.addAttribute("estudiante", estudiante);

        model.addAttribute("facultades", facultadService.obtenerTodos());

        return "formulario-estudiante";
        
    }

    @PostMapping("/guardar")
    public String guardarEstudiante(@ModelAttribute Estudiante estudiante) {

        estudianteService.guardar(estudiante);

        return "redirect:/estudiantes";

    }



}
