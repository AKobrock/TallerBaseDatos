package com.dreamteam.taller.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.stereotype.Repository;

import com.dreamteam.taller.model.ReporteProcesos;

@Repository
public interface IReporteProcesos extends JpaRepository <ReporteProcesos, Integer> {
    
    @Procedure(procedureName = "pkg_gestion_clientes.procesar_caso9")
    void proceso9Ejecucion();

    @Procedure(procedureName="PKG_GESTION_CLIENTES.procesar_caso10")
    void proceso10Ejecucion();

    @Modifying
    @Query(value = "TRUNCATE TABLE REPORTE_PROCESOS", nativeQuery = true)
    public void truncarTabla();

}
