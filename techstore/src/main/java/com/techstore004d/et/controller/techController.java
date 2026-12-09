package com.techstore004d.et.controller;

import java.util.ArrayList;

import com.techstore004d.et.dao.TechDAO;
import com.techstore004d.et.model.Consola;
import com.techstore004d.et.model.Dispositivos;
import com.techstore004d.et.model.Notebook;
import com.techstore004d.et.model.Smartphone;

public class TechController {

    private TechDAO dispoDao;

    public TechController(){
        this.dispoDao = new TechDAO();
    }

    public boolean registrar_equipo(int id,String codigo,String tipo,String marca,String modelo,String estado,int precio_reparacion,int tiempo_dias,int costo_pieza,String tarjeta_graifca,int ram_gb,int almacenamiento_gb,int camara_mp,int cantidad_controles,boolean juego_incluido, int idCliente){
        if (codigo == null || codigo.isBlank()||
            tipo == null || tipo.isBlank()||
            marca == null || marca.isBlank()||
            modelo == null || modelo.isBlank()|| 
            estado == null || estado.isBlank()||
            precio_reparacion == 0 ||
            tiempo_dias == 0 ||
            costo_pieza == 0)return false;
            int cantidad = 0;
            for (Dispositivos d : obtener_equipos()){
                if (d.getIdCliente() == idCliente) {
                    cantidad++;
                }
            } if (cantidad >= 2) {
                return false;
            }
        try {
            if ("NOTEBOOK".equalsIgnoreCase(tipo)){
                Dispositivos nuevo = new Notebook(codigo, marca, modelo, estado, precio_reparacion, tiempo_dias, costo_pieza, tarjeta_graifca, ram_gb);
<<<<<<< HEAD
                nuevo.setIdCliente(idCliente);
                return techDao.guardarDispositivo(nuevo);
=======
                return dispoDao.guardadDispositivo(nuevo);
>>>>>>> 4a774b13198ab999d07437d2fc47769143cc5df7

            }
            else if ("CONSOLA".equalsIgnoreCase(tipo)){
                Dispositivos nuevo = new Consola(codigo, marca, modelo, estado, precio_reparacion, tiempo_dias,costo_pieza ,cantidad_controles, juego_incluido);
<<<<<<< HEAD
                nuevo.setIdCliente(idCliente);
                return techDao.guardarDispositivo(nuevo);
=======
                return dispoDao.guardadDispositivo(nuevo);
>>>>>>> 4a774b13198ab999d07437d2fc47769143cc5df7

            }
            else if ("SMARTPHONE".equalsIgnoreCase(tipo)){
                Dispositivos nuevo = new Smartphone(codigo, marca, modelo, estado, precio_reparacion, tiempo_dias, costo_pieza, almacenamiento_gb, camara_mp);
<<<<<<< HEAD
                nuevo.setIdCliente(idCliente);
                return techDao.guardarDispositivo(nuevo);
=======
                return dispoDao.guardadDispositivo(nuevo);
>>>>>>> 4a774b13198ab999d07437d2fc47769143cc5df7
            }
            else {
                return false;
            }
        } catch (Exception e) {
            System.out.println("error intente denuevo");
            return false;
        }
    }
    public boolean actualizar_equipo(int id,String codigo,String tipo,String marca,String modelo,String estado,int precio_reparacion,int tiempo_dias,int costo_pieza,String tarjeta_graifca,int ram_gb,int almacenamiento_gb,int camara_mp,int cantidad_controles,boolean juego_incluido, int idCliente){
    if (id <= 0)return false;
        try {
            if ("NOTEBOOK".equalsIgnoreCase(tipo)){
<<<<<<< HEAD
                Dispositivos actualizate = new Notebook(id, codigo, marca, modelo, estado, precio_reparacion, tiempo_dias, costo_pieza, tarjeta_graifca, ram_gb);
                actualizate.setIdCliente(idCliente);
                return techDao.actualizarDispositivo(actualizate);

            }
            else if ("CONSOLA".equalsIgnoreCase(tipo)){
                Dispositivos actualizate = new Consola(id, codigo, marca, modelo, estado, precio_reparacion, tiempo_dias,costo_pieza,cantidad_controles, juego_incluido);
                actualizate.setIdCliente(idCliente);
                return techDao.actualizarDispositivo(actualizate);

            }
            else if ("SMARTPHONE".equalsIgnoreCase(tipo)){
                Dispositivos actualizate = new Smartphone(id, codigo, marca, modelo, estado, precio_reparacion, tiempo_dias,costo_pieza, almacenamiento_gb, camara_mp);
                actualizate.setIdCliente(idCliente);
                return techDao.actualizarDispositivo(actualizate);
=======
                Dispositivos actualizate = new Notebook(codigo, marca, modelo, estado, precio_reparacion, tiempo_dias, costo_pieza, tarjeta_graifca, ram_gb);
                return dispoDao.actualizarDispositivo(actualizate);

            }
            else if ("CONSOLA".equalsIgnoreCase(tipo)){
                Dispositivos actualizate = new Consola(codigo, marca, modelo, estado, precio_reparacion, tiempo_dias,costo_pieza,cantidad_controles, juego_incluido);
                return dispoDao.actualizarDispositivo(actualizate);

            }
            else if ("SMARTPHONE".equalsIgnoreCase(tipo)){
                Dispositivos actualizate = new Smartphone(codigo, marca, modelo, estado, precio_reparacion, tiempo_dias,costo_pieza, almacenamiento_gb, camara_mp);
                return dispoDao.actualizarDispositivo(actualizate);
>>>>>>> 4a774b13198ab999d07437d2fc47769143cc5df7
            }
            else {
                return false;
            }
        } catch (Exception e) {
            System.out.println("error intente denuevo");
            return false;
        }
    }
    public ArrayList<Dispositivos> obtener_equipos(){
        return dispoDao.obtenerDispositivos();
    }
    public boolean eliminar_equipo(int id){
        if (id <= 0) return false;
        return dispoDao.eliminarDispositivo(id);
    }
    
}
