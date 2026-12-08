package com.techstore004d.et.repository;

import java.util.ArrayList;
import java.util.Objects;

import com.techstore004d.et.dao.ClienteDAO;
import com.techstore004d.et.model.Cliente;

public class ClienteRepository {
    private final ClienteDAO clienteDAO;

    public ClienteRepository(ClienteDAO clienteDAO) {
        this.clienteDAO = Objects.requireNonNull(clienteDAO, "El DAO de clientes es obligatorio");
    }

    public void registrar(Cliente cliente) {
        Objects.requireNonNull(cliente, "El cliente es obligatorio");
        clienteDAO.guardarCliente(cliente);
    }

    public ArrayList<Cliente> listar() {
        return clienteDAO.obtenerClientes();
    }

    public boolean actualizar(Cliente cliente) {
        Objects.requireNonNull(cliente, "El cliente es obligatorio");
        return clienteDAO.actualizarCliente(cliente);
    }

    public void eliminar(Cliente cliente) {
        Objects.requireNonNull(cliente, "El cliente es obligatorio");
        clienteDAO.eliminarCliente(cliente.getId());
    }
}
