package com.techstore004d.et.model;

public class Notebook extends Dispositivos{
    private String tarjetaGrafica;
    private int ramGB;
    
    public Notebook(String codigo, String marca, String modelo, String estado, int precioReparacion, int tiempoDias,
            int costoPieza, String tarjetaGrafica, int ramGB) {
        super(codigo, marca, modelo, estado, precioReparacion, tiempoDias, costoPieza);
        this.tarjetaGrafica = tarjetaGrafica;
        this.ramGB = ramGB;
    }

    public Notebook(int id, String codigo, String marca, String modelo, String estado, int precioReparacion,
            int tiempoDias, int costoPieza, String tarjetaGrafica, int ramGB) {
        super(id, codigo, marca, modelo, estado, precioReparacion, tiempoDias, costoPieza);
        this.tarjetaGrafica = tarjetaGrafica;
        this.ramGB = ramGB;
    }

    
    public String getTarjetaGrafica() {
        return tarjetaGrafica;
    }
    public void setTarjetaGrafica(String tarjetaGrafica) {
        this.tarjetaGrafica = tarjetaGrafica;
    }
    public int getRamGB() {
        return ramGB;
    }
    public void setRamGB(int ramGB) {
        this.ramGB = ramGB;
    }

    @Override
    public String getTipo() {
        return "NOTEBOOK";
    }

    @Override
    public int calcularPresupuestoReparacion() {
        return getCostoPieza() + getPrecioReparacion();
    }

    @Override
    public String getDetalles() {
        return "Tarjeta gráfica: " + getTarjetaGrafica() + " | Ram: " + getRamGB() + " GB";
    }

    @Override
    public int calcularpresupuesto() {
        return calcularPresupuestoReparacion();
    }
    public void descripcionProblema() {
        super.descripcionProblema();
    }

    public String obtener_descripcion(){
        return  "Notebook" +"("+ getCodigo() + ")" + ": revisar placa ,bateria ,pantalla o sistema";
    }
}
