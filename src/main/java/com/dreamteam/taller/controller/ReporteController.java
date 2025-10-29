package com.dreamteam.taller.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.dreamteam.taller.model.ReporteProcesos;
import com.dreamteam.taller.service.ReporteService;

@Controller
public class ReporteController {
    private final ReporteService reporteServicio;
    
    public ReporteController (ReporteService reporteServicio){
        this.reporteServicio = reporteServicio;
    }

    @GetMapping("/reporte9")
    public String ejecutarLista(Model model){
        reporteServicio.limpiarTabla();
        reporteServicio.ejecutarProceso9();
        List<ReporteProcesos> resumen = reporteServicio.listarTodos();

        model.addAttribute("resumen", resumen);
        return "reporte9";
    }

    @GetMapping("/reporte10")
    public String ejecutarLista10(Model model){
        reporteServicio.limpiarTabla();
        reporteServicio.ejecutarProceso10();
        List<ReporteProcesos> resumen = reporteServicio.listarTodos10();
        model.addAttribute("resumen", resumen);
        return "reporte10";
    }

}



