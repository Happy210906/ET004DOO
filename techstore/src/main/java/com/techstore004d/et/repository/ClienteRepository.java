package com.techstore004d.et.repository;

import java.util.ArrayList;
import java.util.Objects;

import com.techstore004d.et.dao.ClienteDAO;
import com.techstore004d.et.model.Cliente;

public class ClienteRepository {
    private final ClienteDAO clienteDAO;

    public ClienteRepository(ClienteDAO clienteDAO) {
        this.clienteDAO = Objects.requireNonNull(clienteDAO, "El DAO del cliente es obligatorio");
    }

    public void registro(Cliente cliente) {
        Objects.requireNonNull(cliente, "El cliente es obligatorio");
        clienteDAO.guardarCliente(cliente);
    }

    public ArrayList<Cliente> listando() {
        return clienteDAO.obtenerClientes();
    }

    public boolean actualizacion(Cliente cliente) {
        Objects.requireNonNull(cliente, "El cliente es obligatorio");
        return clienteDAO.actualizarCliente(cliente);
    }

    public boolean eliminacion(Cliente cliente) {
        Objects.requireNonNull(cliente, "El cliente es obligatorio");
        return clienteDAO.eliminarCliente(cliente.getId());
    }
}
