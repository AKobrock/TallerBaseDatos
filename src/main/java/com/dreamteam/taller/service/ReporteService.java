package com.dreamteam.taller.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dreamteam.taller.model.ReporteProcesos;
import com.dreamteam.taller.repository.IReporteProcesos;

import jakarta.transaction.Transactional;

@Service
@Transactional //Puede controlar que lo que se haga aqui, lo toma como una transacción
public class ReporteService {
    private final IReporteProcesos reporteProcesos;

    public ReporteService (IReporteProcesos reporteProcesos){
        this.reporteProcesos = reporteProcesos;
    }

    //Vamos a ejecutar el procedimiento almacenado!
    public void ejecutarProceso9 () {
        reporteProcesos.proceso9Ejecucion();
    }

    public List<ReporteProcesos> listarTodos(){
        return reporteProcesos.findAll();
    }

    public void ejecutarProceso10(){
        reporteProcesos.proceso10Ejecucion();
    }

    public List<ReporteProcesos> listarTodos10(){
        return reporteProcesos.findAll();
    }

    public void limpiarTabla(){
        reporteProcesos.truncarTabla();
    }
}
