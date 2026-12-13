package com.techstore004d.et.model;

public abstract class Dispositivos implements CalcularDinero{
    private int id;
    private String codigo;
    private String marca;
    private String modelo;
    private String estado;
    private int precioReparacion;
    private int tiempoDias;
    private int costoPieza;
    private int idCliente;

    
    public Dispositivos(String codigo, String marca, String modelo, String estado, int precioReparacion, int tiempoDias,
            int costoPieza) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.estado = estado;
        this.precioReparacion = precioReparacion;
        this.tiempoDias = tiempoDias;
        this.costoPieza = costoPieza;
    }

    public Dispositivos(int id, String codigo, String marca, String modelo, String estado, int precioReparacion,
            int tiempoDias, int costoPieza) {
        this.id = id;
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.estado = estado;
        this.precioReparacion = precioReparacion;
        this.tiempoDias = tiempoDias;
        this.costoPieza = costoPieza;
    }
    

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getPrecioReparacion() {
        return precioReparacion;
    }
    public void setPrecioReparacion(int precioReparacion) {
        this.precioReparacion = precioReparacion;
    }

    public int getTiempoDias() {
        return tiempoDias;
    }
    public void setTiempoDias(int tiempoDias) {
        this.tiempoDias = tiempoDias;
    }

    public int getCostoPieza() {
        return costoPieza;
    }
    public void setCostoPieza(int costoPieza) {
        this.costoPieza = costoPieza;
    }
    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }


    public abstract String getTipo();

    public abstract int calcularPresupuestoReparacion();

    public abstract String getDetalles();

    @Override 
    public int calcularpresupuesto() {
        return calcularPresupuestoReparacion();
    }
    public void descripcionProblema() {
    }

    public String obtener_descripcion(){
        return "revision de dispostivo";
    }
}