package com.techstore004d.et.repository;

import java.util.ArrayList;
import java.util.Objects;

import com.techstore004d.et.dao.techDAO;
import com.techstore004d.et.model.Dispositivos;

public class DispositivoRepository {
    // Centraliza lógica y usa interfaz DAO
    private final techDAO dispoDAO;

    public DispositivoRepository(techDAO dispoDAO) {
        this.dispoDAO = Objects.requireNonNull(dispoDAO, "El DAO de los dispositivos es obligatorio");
    }

    public void registrar(Dispositivos dispo) {
        Objects.requireNonNull(dispo, "El dispositivo es obligatorio");
        dispoDAO.guardarDispositivo(dispo);
    }

    public ArrayList<Dispositivos> listar() {
        return dispoDAO.obtenerDispositivos();
    }

    public boolean actualizar(Dispositivos dispo) {
        Objects.requireNonNull(dispo, "El dispositivo es obligatorio");
        return dispoDAO.actualizarDispositivo(dispo);
    }

    public void eliminar(Dispositivos dispo) {
        Objects.requireNonNull(dispo, "El dispositivo es obligatorio");
        dispoDAO.eliminarDispositivo(dispo.getId());
    }
}
