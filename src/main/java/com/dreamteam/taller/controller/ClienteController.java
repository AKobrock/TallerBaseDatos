package com.dreamteam.taller.controller;

import com.dreamteam.taller.model.Cliente;
import com.dreamteam.taller.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    // 🔍 Consultar cliente por RUT
    @GetMapping("/{rut}")
    public Optional<Cliente> buscarPorRut(@PathVariable String rut) {
        return clienteService.buscarPorRut(rut);
    }

    // 🔄 Modificar cantidad de tarjetas
    @PutMapping("/{rut}/tarjetas/{nuevaCantidad}")
    public Cliente actualizarCantidadTarjetas(
            @PathVariable String rut,
            @PathVariable int nuevaCantidad) {
        return clienteService.actualizarCantidadTarjetas(rut, nuevaCantidad);
    }

    
}
