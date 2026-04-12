package com.caso1.fleetmanager.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.caso1.fleetmanager.model.Auto;

@Repository
public class AutoRepository {
    private List<Auto> listaAutos = new ArrayList<>();

    public List<Auto> obtenerAutos() {
        return listaAutos;
    }
    
}
