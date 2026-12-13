package com.techstore004d.et.model;

public class Smartphone extends Dispositivos{
    private int almacenamientoGB;
    private int camaraMp;

    public Smartphone(String codigo, String marca, String modelo, String estado, int precioReparacion, int tiempoDias,
            int costoPieza, int almacenamientoGB, int camaraMp) {
        super(codigo, marca, modelo, estado, precioReparacion, tiempoDias, costoPieza);
        this.almacenamientoGB = almacenamientoGB;
        this.camaraMp = camaraMp;
    }

    public Smartphone(int id, String codigo, String marca, String modelo, String estado, int precioReparacion,
            int tiempoDias, int costoPieza, int almacenamientoGB, int camaraMp) {
        super(id, codigo, marca, modelo, estado, precioReparacion, tiempoDias, costoPieza);
        this.almacenamientoGB = almacenamientoGB;
        this.camaraMp = camaraMp;
    }

    
    public int getAlmacenamientoGB() {
        return almacenamientoGB;
    }
    public void setAlmacenamientoGB(int almacenamientoGB) {
        this.almacenamientoGB = almacenamientoGB;
    }
    public int getCamaraMp() {
        return camaraMp;
    }
    public void setCamaraMp(int camaraMp) {
        this.camaraMp = camaraMp;
    }

    @Override
    public String getTipo() {
        return "SMARTPHONE";
    }

    @Override
    public int calcularPresupuestoReparacion() {
        return getCostoPieza() + getPrecioReparacion();
    }

    @Override
    public String getDetalles() {
        return "Almacenamiento" + getAlmacenamientoGB() + " GB | Cámara: " + getCamaraMp() + " Mp";
    }

    @Override
    public void descripcionProblema() {
        super.descripcionProblema();
    }
    public String obtener_descripcion(){
        return  "Smartphone" +"("+ getCodigo() + ")" + ": revisar bateria ,pantalla o camara ";
    }
    public int calcularpresupuesto() {
        return calcularPresupuestoReparacion();
    }
}
