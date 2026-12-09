package com.techstore004d.et.controller;

import java.util.ArrayList;

import com.techstore004d.et.dao.ClienteDAO;
import com.techstore004d.et.model.Cliente;

public class ClienteController {
    private ClienteDAO clienteDao;
    public ClienteController(){
        this.clienteDao = new ClienteDAO();
    }
    public boolean registrar_cliente(String rut,String nombre,String apellido,String telefono,String correo){
        if(rut == null || rut.isBlank()||
        nombre == null || nombre.isBlank()||
        apellido == null || apellido.isBlank()||
        telefono == null || telefono.isBlank()||
        correo == null || correo.isBlank()) return false;
        try {
            Cliente nuevo = new Cliente(rut, nombre, apellido, telefono, correo);
            return clienteDao.guardarCliente(nuevo);
        } catch (Exception e) {
            System.out.println("error");
            return false;
        }
    }
    public boolean actualizar_cliente(int id,String rut,String nombre,String apellido,String telefono,String correo){
        if(id <= 0) return false;
        try {
            Cliente actualizado = new Cliente(id,rut, nombre, apellido, telefono, correo);
            return clienteDao.actualizarCliente(actualizado);
        } catch (Exception e) {
            System.out.println("error");
            return false;
        }
    }

    public ArrayList<Cliente> obtener_Clientes(){
        return clienteDao.obtenerClientes();
    }

    public boolean eliminar_cliente(int id){
        if (id <= 0) return false;
        return clienteDao.eliminarCliente(id);
    }

}
