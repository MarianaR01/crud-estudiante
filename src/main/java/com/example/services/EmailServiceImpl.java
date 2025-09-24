package com.example.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dao.EmailDao;
import com.example.entities.Email;

@Service
public class EmailServiceImpl implements EmailService {

    private final EmailDao emailDao;

    public EmailServiceImpl(EmailDao emailDao) {

        this.emailDao = emailDao;

    }

    @Override
    public List<Email> obtenerTodos() {
        
        return emailDao.findAll();

    }

}
