package com.techstore004d.et.controller;

import java.util.ArrayList;

import com.techstore004d.et.dao.TechDAO;
import com.techstore004d.et.model.Dispositivos;
import com.techstore004d.et.repository.DispositivoRepository;

public class TechController {
    private  DispositivoRepository dispositivoRepository;

    public TechController(){
        this.dispositivoRepository = new DispositivoRepository(new TechDAO());
    }

    public void registrar_dispo(Dispositivos dispo){
        dispositivoRepository.registrar(dispo);
    }
    
    public ArrayList<Dispositivos> obtener_Dispositivos(){
        return dispositivoRepository.listar();
    }

    public void eliminar_dispositivo(Dispositivos dispo){
        dispositivoRepository.eliminar(dispo);
    }

    public boolean actualizar_dispositivo(Dispositivos dispo){
        return dispositivoRepository.actualizar(dispo);
    }
}
