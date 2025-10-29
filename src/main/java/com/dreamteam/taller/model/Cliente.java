package com.dreamteam.taller.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Cliente {
    @Id
    private String rutCliente;
    private String nombreCliente;
    private String direccionCliente;
    private String comuna;
    private String provincia;
    private String region;
    private String email;
    private String telefono;
    private Date fechaNacimiento;
    private Date fechaInscripcion;
    private String tipoCliente;
    private double sueldo;
    private int cantidadTarjetas;
}
