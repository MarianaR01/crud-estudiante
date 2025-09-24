package com.example.services;

import java.util.List;

import com.example.entities.Estudiante;

public interface EstudianteService {

    List<Estudiante> obtenerTodos();

    void guardar(Estudiante estudiante);

}
