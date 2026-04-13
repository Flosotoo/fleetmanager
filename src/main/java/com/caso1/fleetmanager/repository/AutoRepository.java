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

    public Auto autoPorPatente(String patente) {
        for(Auto auto : listaAutos){
            if(patente.equals(auto.getPatente())){
                return auto;
            }
        }
        return null;
    }

    public Auto agregar(Auto auto) {
        listaAutos.add(auto);
        return auto;
    }

    public Auto modificarAuto(String patente, Auto auto) {
        Auto buscado = autoPorPatente(patente);
        if(buscado != null){
            buscado.setPatente(auto.getPatente());
            buscado.setMarca(auto.getMarca());
            buscado.setTipoVehiculo(auto.getTipoVehiculo());
            buscado.setEstadoVehiculo(auto.getEstadoVehiculo());
            buscado.setCapCarga(auto.getCapCarga());
            buscado.setFechaRegistro(auto.getFechaRegistro());
            return buscado;
        }
        return null;
    }

    
}
