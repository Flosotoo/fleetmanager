package com.caso1.fleetmanager.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.caso1.fleetmanager.model.Auto;
import com.caso1.fleetmanager.model.EstadoVehiculo;
import com.caso1.fleetmanager.model.TipoVehiculo;

@Repository
public class AutoRepository {
    private final List<Auto> listaAutos = new ArrayList<>();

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
        if(autoPorPatente(auto.getPatente()) != null){
            return null;
        }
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

    public String borrar(String patente) {
        if(listaAutos.remove(autoPorPatente(patente))){
            return "Auto eliminado";
        }
        return "Error al eliminar";
    }

    public void seed() {
        agregar(new Auto("SHG23F", "Toyota",TipoVehiculo.auto, EstadoVehiculo.en_mantencion, 60, 2023));
        agregar(new Auto("HGDR45W", "Hyundai", TipoVehiculo.auto, EstadoVehiculo.en_mantencion, 60, 2020));
        agregar(new Auto("MT001", "Yamaha", TipoVehiculo.moto, EstadoVehiculo.inactivo, 12, 2021));
        agregar(new Auto("MT002", "Kawasaki", TipoVehiculo.moto, EstadoVehiculo.activo, 10, 2019));
        agregar(new Auto("CAM001", "Volvo", TipoVehiculo.camion, EstadoVehiculo.activo, 5000, 2018));
        agregar(new Auto("FUR001", "Mercedes", TipoVehiculo.furgon, EstadoVehiculo.en_mantencion, 1200, 2024));
    }

    
}
