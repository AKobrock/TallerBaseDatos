package com.dreamteam.taller.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tarjeta {

    private String numeroTarjeta;
    private String tipoCliente;
    private double cupoCompra;
    private double cupoAvances;
    private double cupoSuperAvances;
    private double cupoDispCompra;
    private double cupoDispSpAvance;
}
