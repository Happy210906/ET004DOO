package com.techstore004d.et.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import com.techstore004d.et.database.ConexionDB;
import com.techstore004d.et.model.Consola;
import com.techstore004d.et.model.Dispositivos;
import com.techstore004d.et.model.Notebook;
import com.techstore004d.et.model.Smartphone;

public class TechDAO {
    // Implementa el interfaz DAO PreparedStatement
    public boolean guardarDispositivo(Dispositivos dispositivo) {
        String sql = "INSERT INTO dispositivos (codigo, tipo, marca, modelo, estado, precio_reparacion, tiempo_dias, costo_pieza, tarjeta_grafica, ram_gb, almacenamiento_gb, camara_mp, cantidad_controles, juego_incluido, id_cliente) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, dispositivo.getCodigo());
                ps.setString(3, dispositivo.getMarca());
                ps.setString(4, dispositivo.getModelo());
                ps.setString(5, dispositivo.getEstado());
                ps.setInt(6, dispositivo.getPrecioReparacion());
                ps.setInt(7, dispositivo.getTiempoDias());
                ps.setInt(8, dispositivo.getCostoPieza());
                if (dispositivo instanceof Notebook notebook) {
                    ps.setString(2, "NOTEBOOK");
                    ps.setString(9, notebook.getTarjetaGrafica());
                    ps.setInt(10, notebook.getRamGB());
                    ps.setNull(11, Types.INTEGER);
                    ps.setNull(12, Types.INTEGER);
                    ps.setNull(13, Types.INTEGER);
                    ps.setNull(14, Types.CHAR);
                } else if (dispositivo instanceof Smartphone smartphone) {
                    ps.setString(2, "SMARTPHONE");
                    ps.setNull(9, Types.VARCHAR);
                    ps.setNull(10, Types.INTEGER);
                    ps.setInt(11, smartphone.getAlmacenamientoGB());
                    ps.setInt(12, smartphone.getCamaraMp());
                    ps.setNull(13, Types.INTEGER);
                    ps.setNull(14, Types.CHAR);
                } else if (dispositivo instanceof Consola consola) {
                    ps.setString(2, "CONSOLA");
                    ps.setNull(9, Types.VARCHAR);
                    ps.setNull(10, Types.INTEGER);
                    ps.setNull(11, Types.INTEGER);
                    ps.setNull(12, Types.INTEGER);
                    ps.setInt(13, consola.getCantidadControles());
                    ps.setString(14, consola.isJuegoIncluido()? "S" : "N");
                }
                ps.setInt(15, dispositivo.getIdCliente());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar dispositivo: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Dispositivos> obtenerDispositivos() {
        ArrayList<Dispositivos> listaDispositivos = new ArrayList<>();
        String sql = "SELECT id, codigo, tipo, marca, modelo, estado, precio_reparacion, tiempo_dias, costo_pieza, tarjeta_grafica, ram_gb, almacenamiento_gb, camara_mp, cantidad_controles, juego_incluido, id_cliente FROM dispositivos ORDER BY id ASC";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String tipo = rs.getString("tipo");
                    String codigo = rs.getString("codigo");
                    String marca = rs.getString("marca");
                    String modelo = rs.getString("modelo");
                    String estado = rs.getString("estado");
                    int precioReparacion = rs.getInt("precio_reparacion");
                    int tiempoDias = rs.getInt("tiempo_dias");
                    int costoPieza = rs.getInt("costo_pieza");
                    int idCliente = rs.getInt("id_cliente");
                    if ("NOTEBOOK".equalsIgnoreCase(tipo)) {
                        String tarjetaGrafica = rs.getString("tarjeta_grafica");
                        int ramGB = rs.getInt("ram_gb");
                        Dispositivos dispo = new Notebook(id, codigo, marca, modelo, estado, precioReparacion, tiempoDias, costoPieza, tarjetaGrafica, ramGB);
                        dispo.setIdCliente(idCliente);
                        listaDispositivos.add(dispo);
                    } else if ("SMARTPHONE".equalsIgnoreCase(tipo)) {
                        int almacenamientoGB = rs.getInt("almacenamiento_gb");
                        int camaraMp = rs.getInt("camara_mp");
                        Dispositivos dispo = new Smartphone(id, codigo, marca, modelo, estado, precioReparacion, tiempoDias, costoPieza, almacenamientoGB, camaraMp);
                        dispo.setIdCliente(idCliente);
                        listaDispositivos.add(dispo);
                    } else if ("CONSOLA".equalsIgnoreCase(tipo)) {
                        int cantidadControles = rs.getInt("cantidad_controles");
                        boolean juegoIncluido = "S".equalsIgnoreCase(rs.getString("juego_incluido"));
                        Dispositivos dispo = new Consola(id, codigo, marca, modelo, estado, precioReparacion, tiempoDias, costoPieza, cantidadControles, juegoIncluido);
                        dispo.setIdCliente(idCliente);
                        listaDispositivos.add(dispo);
                    }
                }
            } catch (SQLException e) {
                System.out.println("Error al listar dispositivos: " + e.getMessage());
            }
        return listaDispositivos;
    }

    public boolean actualizarDispositivo(Dispositivos dispositivo) {
        String sql = "UPDATE dispositivos SET codigo=?, tipo=?, marca=?, modelo=?, estado=?, precio_reparacion=?, tiempo_dias=?, costo_pieza=?, tarjeta_grafica=?, ram_gb=?, almacenamiento_gb=?, camara_mp=?, cantidad_controles=?, juego_incluido=?, id_cliente=? WHERE id=?";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, dispositivo.getCodigo());
                ps.setString(3, dispositivo.getMarca());
                ps.setString(4, dispositivo.getModelo());
                ps.setString(5, dispositivo.getEstado());
                ps.setInt(6, dispositivo.getPrecioReparacion());
                ps.setInt(7, dispositivo.getTiempoDias());
                ps.setInt(8, dispositivo.getCostoPieza());
                ps.setInt(15, dispositivo.getIdCliente());
                if (dispositivo instanceof Notebook notebook) {
                    ps.setString(2, "NOTEBOOK");
                    ps.setString(9, notebook.getTarjetaGrafica());
                    ps.setInt(10, notebook.getRamGB());
                    ps.setNull(11, Types.INTEGER);
                    ps.setNull(12, Types.INTEGER);
                    ps.setNull(13, Types.INTEGER);
                    ps.setNull(14, Types.CHAR);
                } else if (dispositivo instanceof Smartphone smartphone) {
                    ps.setString(2, "SMARTPHONE");
                    ps.setNull(9, Types.VARCHAR);
                    ps.setNull(10, Types.INTEGER);
                    ps.setInt(11, smartphone.getAlmacenamientoGB());
                    ps.setInt(12, smartphone.getCamaraMp());
                    ps.setNull(13, Types.INTEGER);
                    ps.setNull(14, Types.CHAR);
                } else if (dispositivo instanceof Consola consola) {
                    ps.setString(2, "CONSOLA");
                    ps.setNull(9, Types.VARCHAR);
                    ps.setNull(10, Types.INTEGER);
                    ps.setNull(11, Types.INTEGER);
                    ps.setNull(12, Types.INTEGER);
                    ps.setInt(13, consola.getCantidadControles());
                    ps.setString(14, consola.isJuegoIncluido()? "S" : "N");
                }
                ps.setInt(16, dispositivo.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar dispositivo: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarDispositivo(int id) {
        String sql = "DELETE FROM dispositivos WHERE id=?";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar dispositivo: " + e.getMessage());
            return false;
        }
    }
}
