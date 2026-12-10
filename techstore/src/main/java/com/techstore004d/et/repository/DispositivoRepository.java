package com.techstore004d.et.repository;

import java.util.ArrayList;
import java.util.Objects;

import com.techstore004d.et.dao.TechDAO;
import com.techstore004d.et.model.Dispositivos;

public class DispositivoRepository {
    // Centraliza lógica y usa interfaz DAO
    private final TechDAO techDAO;

    public DispositivoRepository(TechDAO techDAO) {
        this.techDAO = Objects.requireNonNull(techDAO, "El DAO de los dispositivos es obligatorio");
    }

    public void registrar(Dispositivos dispo) {
        Objects.requireNonNull(dispo, "El dispositivo es obligatorio");
        techDAO.guardarDispositivo(dispo);
    }

    public ArrayList<Dispositivos> listar() {
        return techDAO.obtenerDispositivos();
    }

    public boolean actualizar(Dispositivos dispo) {
        Objects.requireNonNull(dispo, "El dispositivo es obligatorio");
        return techDAO.actualizarDispositivo(dispo);
    }

    public void eliminar(Dispositivos dispo) {
        Objects.requireNonNull(dispo, "El dispositivo es obligatorio");
        techDAO.eliminarDispositivo(dispo.getId());
    }
}
