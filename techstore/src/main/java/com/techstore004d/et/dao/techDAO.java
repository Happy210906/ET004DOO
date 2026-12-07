package com.techstore004d.et.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

import com.techstore004d.et.database.ConexionDB;
import com.techstore004d.et.model.Cliente;
import com.techstore004d.et.model.Dispositivos;

public class techDAO {
    // Implementa el interfaz DAO PreparedStatement

    public boolean guardarCliente(Cliente cliente) {
        String sql = "INSERT INTO clientes (rut, nombre, apellido, telefono, correo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getApellido());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getCorreo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar cliente" + e.getMessage());
            return false;
        }
    }

    public ArrayList<Cliente> obtenerClientes() {
        ArrayList<Cliente> listaClientes = new ArrayList<>();
        String sql = "SELECT id, rut, nombre, apellido, telefono, correo FROM clientes ORDER BY id ASC";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String rut = rs.getString("rut");
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                String telefono = rs.getString("telefono");
                String correo = rs.getString("correo");
                Cliente cl = new Cliente(id, rut, nombre, apellido, telefono, correo);
                listaClientes.add(cl);
            }
        } catch (SQLException e) {
            System.out.println("Error al guardar cliente" + e.getMessage());
            return false;
        }
        return listaClientes;
    }

    public boolean actualizarCliente(Cliente cliente) {
        String sql = "UPDATE clientes SET rut=?, nombre=?, apellido=?, telefono=?, correo=? WHERE id=?";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getApellido());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getCorreo());
            ps.setInt(6, cliente.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar cliente" + e.getMessage());
            return false;
        }
    }

    public boolean eliminarCliente (int id) {
        String sql = "DELETE FROM clientes WHERE id=?";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar cliente" + e.getMessage());
            return false;
        }
    }
}
