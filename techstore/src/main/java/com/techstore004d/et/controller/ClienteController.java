package com.techstore004d.et.controller;

import java.util.ArrayList;

import com.techstore004d.et.dao.ClienteDAO;
import com.techstore004d.et.model.Cliente;
import com.techstore004d.et.repository.ClienteRepository;

public class ClienteController {
    private ClienteRepository clienteRepository;

    public ClienteController(){
        this.clienteRepository = new ClienteRepository(new ClienteDAO());
    }

    public void registrar_usuario(Cliente cliente){
        clienteRepository.registrar(cliente);
    }

    public ArrayList<Cliente> obtener_cliente(){
        return clienteRepository.listar();
    }
    
    public boolean actualizar_cliente(Cliente cliente){
        return clienteRepository.actualizar(cliente);
    }

    public void eliminar_cliente(Cliente cliente){
        clienteRepository.eliminar(cliente);
    }
    

}
