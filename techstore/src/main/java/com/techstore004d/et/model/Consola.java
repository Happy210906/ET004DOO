package com.techstore004d.et.model;

public class Consola extends Dispositivos {
    private int cantidadControles;
    private boolean juegoIncluido;
    
    public Consola(String codigo, String marca, String modelo, String estado, int precioReparacion, int tiempoDias,
            int costoPieza, int cantidadControles, boolean juegoIncluido) {
        super(codigo, marca, modelo, estado, precioReparacion, tiempoDias, costoPieza);
        this.cantidadControles = cantidadControles;
        this.juegoIncluido = juegoIncluido;
    }

    public Consola(int id, String codigo, String marca, String modelo, String estado, int precioReparacion,
            int tiempoDias, int costoPieza, int cantidadControles, boolean juegoIncluido) {
        super(id, codigo, marca, modelo, estado, precioReparacion, tiempoDias, costoPieza);
        this.cantidadControles = cantidadControles;
        this.juegoIncluido = juegoIncluido;
    }

    
    public int getCantidadControles() {
        return cantidadControles;
    }
    public void setCantidadControles(int cantidadControles) {
        this.cantidadControles = cantidadControles;
    }
    public boolean isJuegoIncluido() {
        return juegoIncluido;
    }
    public void setJuegoIncluido(boolean juegoIncluido) {
        this.juegoIncluido = juegoIncluido;
    }

    @Override
    public String getTipo() {
        return "CONSOLA";
    }

    @Override
    public int calcularPresupuestoReparacion() {
        return getCostoPieza() + getPrecioReparacion();
    }

    @Override
    public String getDetalles() {
        return "Cantidad controles: " + getCantidadControles() + " | ¿Juego incluido?" + isJuegoIncluido();
    }

    @Override
    public int calcularpresupuesto() {
        return calcularPresupuestoReparacion();
    }
    public void descripcionProblema() {
        super.descripcionProblema();
    }
    public String obtener_descripcion(){
        return  "Consola" +"("+ getCodigo() + ")" + ": revisar placa ,Ventilador,controles o conexion de energia";
    }
}
