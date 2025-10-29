package com.dreamteam.taller.service;

import com.dreamteam.taller.model.Cliente;
import com.dreamteam.taller.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public Optional<Cliente> buscarPorRut(String rut) {
        return clienteRepository.findById(rut);
    }

    public Cliente actualizarCantidadTarjetas(String rut, int nuevaCantidad) {
        Optional<Cliente> clienteOpt = clienteRepository.findById(rut);
        if (clienteOpt.isPresent()) {
            Cliente cliente = clienteOpt.get();
            cliente.setCantidadTarjetas(nuevaCantidad);
            return clienteRepository.save(cliente);
        } else {
            throw new RuntimeException("Cliente no encontrado con RUT: " + rut);
        }
    }
}
