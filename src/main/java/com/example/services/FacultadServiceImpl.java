package com.example.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dao.FacultadDao;
import com.example.entities.Facultad;

@Service
public class FacultadServiceImpl implements FacultadService {

    private final FacultadDao facultadDao;

    public FacultadServiceImpl(FacultadDao facultadDao) {

        this.facultadDao = facultadDao;

    }

    @Override
    public List<Facultad> obtenerTodos() {
        
        return facultadDao.findAll();

    }

}
