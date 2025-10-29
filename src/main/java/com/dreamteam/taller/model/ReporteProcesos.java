package com.dreamteam.taller.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="REPORTE_PROCESOS", schema = "ATB")
public class ReporteProcesos{
    @Id
    @Column(name="ID_REPORTE")
    private Integer idReporte;
    private LocalDate fecha;
    @Column(name="TIPO_PROCESO")
    private String tipoProceso;
    private String detalle;

}