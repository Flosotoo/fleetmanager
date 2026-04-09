package com.caso1.fleetmanager.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Auto{
    
    private String patente;
    private String marca;
    private TipoVehiculo tipoVehiculo;
    private EstadoVehiculo estadoVehiculo;
    private int capCarga;
    private int fechaRegistro;
}
