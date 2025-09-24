package com.example.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dao.EstudianteDao;
import com.example.entities.Estudiante;

@Service
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteDao estudianteDao;

    public EstudianteServiceImpl(EstudianteDao estudianteDao) {

        this.estudianteDao = estudianteDao;

    }

    @Override
    public List<Estudiante> obtenerTodos() {
        
        return estudianteDao.findAll();
        
    }

    @Override
    public void guardar(Estudiante estudiante) {
        
        estudianteDao.save(estudiante);
        
    }

}
