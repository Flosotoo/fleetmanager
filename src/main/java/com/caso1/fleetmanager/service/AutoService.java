package com.caso1.fleetmanager.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.caso1.fleetmanager.model.Auto;
import com.caso1.fleetmanager.repository.AutoRepository;

@Service
public class AutoService {
    @Autowired
    private AutoRepository autoRepository;

    public List<Auto> readAll() {
        return autoRepository.obtenerAutos();
    }

    public Auto readByPatente(String patente) {
        return autoRepository.autoPorPatente(patente);
    }

    public Auto create(Auto auto) {
        return autoRepository.agregar(auto);
    }

    public Auto update(String patente, Auto auto) {
        return autoRepository.modificarAuto(patente, auto);
    }

    public String delete(String patente) {
        return autoRepository.borrar(patente);
    }

    public void seed() {
        autoRepository.seed();
    }
    
}
