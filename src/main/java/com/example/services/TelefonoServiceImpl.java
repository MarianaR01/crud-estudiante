package com.example.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dao.TelefonoDao;
import com.example.entities.Telefono;

@Service
public class TelefonoServiceImpl implements TelefonoService {

    private final TelefonoDao telefonoDao;

    public TelefonoServiceImpl(TelefonoDao telefonoDao) {

        this.telefonoDao = telefonoDao;

    }

    @Override
    public List<Telefono> obtenerTodos() {
        
        return telefonoDao.findAll();

    }

}
