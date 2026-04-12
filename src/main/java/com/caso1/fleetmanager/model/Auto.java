package com.caso1.fleetmanager.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Auto{
    @NotBlank(message="Patente no puede estar en blanco")
    private String patente;

    @NotBlank(message="Marca no puede estar en blanco")
    private String marca;

    @NotNull(message="El tipo de vehiculo no puede estar vacio. Puede ser: camion, auto, furgon, moto, bus")
    private TipoVehiculo tipoVehiculo;

    @NotNull(message="El estado del vehiculo no puede estar vacio. Puede ser: activo, en_mantencion, inactivo")
    private EstadoVehiculo estadoVehiculo;

    @Min(value=0, message="Debe ser mayor a 0")
    @Max(value=45000, message="No puede ser mayor a 4500")
    private double capCarga;

    @Min(value=1886, message="No puede ser menor que 1886")
    @Max(value=2026, message="No puede ser mayor de 2026")
    private int fechaRegistro;

    public Auto(double capCarga, EstadoVehiculo estadoVehiculo, int fechaRegistro, String marca, String patente, TipoVehiculo tipoVehiculo) {
        this.capCarga = capCarga;
        this.estadoVehiculo = estadoVehiculo;
        this.fechaRegistro = fechaRegistro;
        this.marca = marca;
        this.patente = patente;
        this.tipoVehiculo = tipoVehiculo;
    }
}
