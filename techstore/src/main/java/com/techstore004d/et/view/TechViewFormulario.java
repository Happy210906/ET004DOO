package com.techstore004d.et.view;

import com.techstore004d.et.controller.ClienteController;
import com.techstore004d.et.controller.TechController;
import com.techstore004d.et.model.Cliente;
import com.techstore004d.et.model.Consola;
import com.techstore004d.et.model.Dispositivos;
import com.techstore004d.et.model.Notebook;
import com.techstore004d.et.model.Smartphone;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TechViewFormulario {
    private TechController techController = new TechController();
    private ClienteController clienteController = new ClienteController();
    private Dispositivos dispositivosEditar;
    private ComboBox<Cliente> cmbCliente;
    private TextField txtid;
    private ComboBox<String> cmbTipo;
    private TextField txtCodigo;
    private TextField txtMarca;
    private TextField txtModelo;
    private ComboBox<String> cmbEstado;
    private TextField txtPrecioreparacion;
    private TextField txtTiempodias;
    private TextField txtCostopiezas;
    private TextField txtAlmacenamiento;
    private TextField txtCamaramp;
    private TextField txtTarjetagrafica;
    private TextField txtRamgb;
    private TextField txtCantidadcontroles;
    private CheckBox chkJuegoIncluido;
    private TextField txtcalcularpresupuesto;
    private Button btncalcularpresupuesto;
    private Button btnguardar;
    private Label lblMensaje;

    public TechViewFormulario(Dispositivos dispositivo){
        configurarFormulario();
        this.dispositivosEditar = dispositivo;
        for (Cliente c : cmbCliente.getItems()){
            if (c.getId() == dispositivo.getIdCliente()) {
                cmbCliente.setValue(c);
                break;
            }
        }
        cmbCliente.setDisable(true);
        txtid.setEditable(false);
        txtCodigo.setEditable(false);
        txtid.setText(String.valueOf(dispositivo.getId()));
        txtCodigo.setText(String.valueOf(dispositivo.getCodigo()));
        txtMarca.setText(String.valueOf(dispositivo.getMarca()));
        txtModelo.setText(String.valueOf(dispositivo.getModelo()));
        cmbEstado.setValue(String.valueOf(dispositivo.getEstado()));
        txtPrecioreparacion.setText(String.valueOf(dispositivo.getPrecioReparacion()));
        txtTiempodias.setText(String.valueOf(dispositivo.getTiempoDias()));
        txtCostopiezas.setText(String.valueOf(dispositivo.getCostoPieza()));
        txtcalcularpresupuesto.setText(String.valueOf(dispositivo.calcularPresupuestoReparacion()));
        if (dispositivo instanceof Notebook) {
            cmbTipo.setValue("NOTEBOOK");
            cmbTipo.fireEvent(new javafx.event.ActionEvent());
            cmbTipo.setDisable(true);
            Notebook nb = (Notebook) dispositivo;
            txtTarjetagrafica.setText(nb.getTarjetaGrafica());
            txtRamgb.setText(String.valueOf(nb.getRamGB()));
        } else if (dispositivo instanceof Consola) {
            cmbTipo.setValue("CONSOLA");
            cmbTipo.fireEvent(new javafx.event.ActionEvent());
            cmbTipo.setDisable(true);
            Consola cs = (Consola) dispositivo;
            txtCantidadcontroles.setText(String.valueOf(cs.getCantidadControles()));
            chkJuegoIncluido.setSelected(cs.isJuegoIncluido());
        } else if (dispositivo instanceof Smartphone){
            cmbTipo.setValue("SMARTPHONE");
            cmbTipo.fireEvent(new javafx.event.ActionEvent());
            cmbTipo.setDisable(true);
            Smartphone ph = (Smartphone) dispositivo;
            txtAlmacenamiento.setText(String.valueOf(ph.getAlmacenamientoGB()));
            txtCamaramp.setText(String.valueOf(ph.getCamaraMp()));
        }
    }

    public TechViewFormulario(){
        configurarFormulario();
    }

    private void configurarFormulario(){

        cmbCliente = new ComboBox<>();
        cmbCliente.setPromptText("Selecciona el cliente: ");
        cmbCliente.getItems().addAll(clienteController.obtener_Clientes());

        txtid = new TextField();
        txtid.setPromptText("Id dispositivo: ");

        cmbTipo = new ComboBox<>();
        cmbTipo.getItems().addAll("NOTEBOOK","CONSOLA","SMARTPHONE");

        txtCodigo = new TextField();
        txtCodigo.setPromptText("Codigo dispositivo: ");

        txtMarca = new TextField();
        txtMarca.setPromptText("Marca dispositivo: ");

        txtModelo = new TextField();
        txtModelo.setPromptText("Modelo dispositivo: ");

        cmbEstado = new ComboBox<>();
        cmbEstado.getItems().addAll("Recibido", "Reparado", "Entregado");

        txtPrecioreparacion = new TextField();
        txtPrecioreparacion.setPromptText("Precio de reparacion: ");

        txtTiempodias = new TextField();
        txtTiempodias.setPromptText("Tiempo de dias: ");

        txtCostopiezas = new TextField();
        txtCostopiezas.setPromptText("Costo de piezas: ");

        txtAlmacenamiento = new TextField();
        txtAlmacenamiento.setPromptText("Almacenamiento dispositivo: ");

        txtCamaramp = new TextField();
        txtCamaramp.setPromptText("CamaraMp: ");

        txtTarjetagrafica = new TextField();
        txtTarjetagrafica.setPromptText("Tarjeta grafica: ");

        txtRamgb = new TextField();
        txtRamgb.setPromptText("Ram GB: ");

        txtCantidadcontroles = new TextField();
        txtCantidadcontroles.setPromptText("Cantidad de controles: ");

        chkJuegoIncluido = new CheckBox("¿Juego incluido?");

        txtcalcularpresupuesto = new TextField();
        txtcalcularpresupuesto.setPromptText("Precio total: ");
        txtcalcularpresupuesto.setEditable(false);

        btncalcularpresupuesto = new Button("Calcular presupuesto");
        btncalcularpresupuesto.setOnAction(e -> {
            try {
                int precioreparacion = Integer.parseInt(txtPrecioreparacion.getText().trim());
                int costopiezas = Integer.parseInt(txtCostopiezas.getText().trim());
                int total = precioreparacion + costopiezas;
                txtcalcularpresupuesto.setText(String.valueOf(total));
            } catch (NumberFormatException ex) {
                lblMensaje.setText("Ingresa numeros validos en el precio y el costo de las piezas.");
            }
        });

        cmbTipo.setOnAction(e -> {
            String elegido = cmbTipo.getValue();
            if (elegido == null) return;
            switch (elegido) {
                case "NOTEBOOK":
                    txtTarjetagrafica.setDisable(false);
                    txtRamgb.setDisable(false);
                    txtAlmacenamiento.setDisable(true);
                    txtAlmacenamiento.clear();
                    txtCamaramp.setDisable(true);
                    txtCamaramp.clear();
                    txtCantidadcontroles.setDisable(true);
                    txtCantidadcontroles.clear();
		            chkJuegoIncluido.setDisable(true);
                    chkJuegoIncluido.setSelected(false);
                    break;
                case "CONSOLA":
                    txtCantidadcontroles.setDisable(false);
                    chkJuegoIncluido.setDisable(false);
                    txtTarjetagrafica.setDisable(true);
                    txtTarjetagrafica.clear();
                    txtRamgb.setDisable(true);
                    txtRamgb.clear();
                    txtAlmacenamiento.setDisable(true);
                    txtAlmacenamiento.clear();
                    txtCamaramp.setDisable(true);
                    txtCamaramp.clear();
                    break;
                case "SMARTPHONE":
                    txtAlmacenamiento.setDisable(false);
                    txtCamaramp.setDisable(false);
                    txtTarjetagrafica.setDisable(true);
                    txtTarjetagrafica.clear();
                    txtRamgb.setDisable(true);
                    txtRamgb.clear();
                    txtCantidadcontroles.setDisable(true);
                    txtCantidadcontroles.clear();
                    chkJuegoIncluido.setDisable(true);
                    chkJuegoIncluido.setSelected(false);
                    break;
            }
        });

        lblMensaje = new Label();

        btnguardar = new Button("Guardar Detalles.");

        btnguardar.setOnAction(e -> {
            try {
                Cliente cliente = cmbCliente.getValue();
                if (cliente == null) {
                    lblMensaje.setText("Debes elegir un cliente");
                    return;
                }
                int id = Integer.parseInt(txtid.getText());
                String tipo = cmbTipo.getValue();
                if (tipo == null) {
                        lblMensaje.setText("Debe indicar un tipo de dispositivo.");
                        return;
                    }
                String codigo = txtCodigo.getText();
                String marca = txtMarca.getText();
                String modelo = txtModelo.getText();
                String estado = cmbEstado.getValue();
                if (estado == null) {
                    lblMensaje.setText("Indique el estado del dispositivo.");
                    return;
                }
                int precioreparacion = Integer.parseInt(txtPrecioreparacion.getText());
                int tiempodias = Integer.parseInt(txtTiempodias.getText());
                int costopiezas = Integer.parseInt(txtCostopiezas.getText());
                int almacenamiento = 0;
                if (txtAlmacenamiento.isDisabled() || txtAlmacenamiento.getText().isBlank()) {
                    almacenamiento = 0;
                } else{
                    almacenamiento = Integer.parseInt(txtAlmacenamiento.getText());
                }
                int camaramp = 0;
                if (txtCamaramp.isDisabled() || txtCamaramp.getText().isBlank()) {
                    camaramp = 0;
                } else{
                    camaramp = Integer.parseInt(txtCamaramp.getText());
                }
                String tarjetagrafica = txtTarjetagrafica.getText();
                int ramgb = 0;
                if (txtRamgb.isDisabled() || txtRamgb.getText().isBlank()) {
                    ramgb = 0;
                } else{
                    ramgb = Integer.parseInt(txtRamgb.getText());
                }
                int cantidadcontroles = 0;
                if (txtCantidadcontroles.isDisabled() || txtCantidadcontroles.getText().isBlank()) {
                    cantidadcontroles = 0;
                } else{
                    cantidadcontroles = Integer.parseInt(txtCantidadcontroles.getText());
                }

                boolean guardar = false;

                if (dispositivosEditar == null) {
                    guardar = techController.registrar_equipo(id, codigo, tipo, marca, modelo, estado, precioreparacion, tiempodias, costopiezas, tarjetagrafica, ramgb, almacenamiento, camaramp, cantidadcontroles, chkJuegoIncluido.isSelected(), cliente.getId());
                } else{
                    guardar = techController.actualizar_equipo(id, codigo, tipo, marca, modelo, estado, precioreparacion, tiempodias, costopiezas, tarjetagrafica, ramgb, almacenamiento, camaramp, cantidadcontroles, chkJuegoIncluido.isSelected(), cliente.getId());
                }

                if (guardar) {
                    cmbCliente.setValue(null);
                    txtid.clear();
                    cmbTipo.setValue(null);
                    txtCodigo.clear();
                    txtMarca.clear();
                    txtModelo.clear();
                    cmbEstado.setValue(null);
                    txtPrecioreparacion.clear();
                    txtTiempodias.clear();
                    txtCostopiezas.clear();
                    txtAlmacenamiento.clear();
                    txtCamaramp.clear();
                    txtTarjetagrafica.clear();
                    txtRamgb.clear();
                    txtCantidadcontroles.clear();
                    chkJuegoIncluido.setSelected(false);
                    txtcalcularpresupuesto.clear();
                    ((Stage) btnguardar.getScene().getWindow()).close();
                } else{
                    lblMensaje.setText("No se pudieron guardar los datos.");
                }
            } catch (NumberFormatException ex) {
                lblMensaje.setText("Error: formato numerico no reconocido");
            }
        });

    }

    public Scene formularioScene(){
        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(cmbCliente, txtid, cmbTipo, txtCodigo, txtMarca, txtModelo, cmbEstado, txtPrecioreparacion, txtTiempodias, txtCostopiezas, txtAlmacenamiento, txtCamaramp, txtTarjetagrafica, txtRamgb, txtCantidadcontroles, chkJuegoIncluido, btncalcularpresupuesto, txtcalcularpresupuesto, btnguardar, lblMensaje);
        Scene escena = new Scene(vbox, 450, 650);
        return escena;
    }

}
