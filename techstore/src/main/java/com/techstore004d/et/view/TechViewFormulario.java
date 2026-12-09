package com.techstore004d.et.view;

import com.techstore004d.et.controller.TechController;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class TechViewFormulario {
    private TechController techController = new TechController();
    private TextField txtid;
    private ComboBox<String> cmbTipo;
    private TextField txtCodigo;
    private TextField txtMarca;
    private TextField txtModelo;
    private TextField txtEstado;
    private TextField txtPrecioreparacion;
    private TextField txtTiempodias;
    private TextField txtCostopiezas;
    private TextField txtAlmacenamiento;
    private TextField txtCamaramp;
    private TextField txtTarjetagrafica;
    private TextField txtRamgb;
    private TextField txtCantidadcontroles;
    private CheckBox chkJuegoIncluido;
    private Button btnguardar;
    private Label lblMensaje;

    public TechViewFormulario(){

        configurarFormulario();
    }

    private void configurarFormulario(){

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

        txtEstado = new TextField();
        txtEstado.setPromptText("Estado dispositivo: ");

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
                    break;
                case "SMARTPHONE":
                    break;
            }
        });

        lblMensaje = new Label();

        btnguardar = new Button("Guardar Detalles.");

        btnguardar.setOnAction(e -> {
            try {
                int id = Integer.parseInt(txtid.getText());
                String tipo = cmbTipo.getValue();
                String codigo = txtCodigo.getText();
                String marca = txtMarca.getText();
                String modelo = txtModelo.getText();
                String estado = txtEstado.getText();
                int precioreparacion = Integer.parseInt(txtPrecioreparacion.getText());
                int tiempodias = Integer.parseInt(txtTiempodias.getText());
                int costopiezas = Integer.parseInt(txtCostopiezas.getText());
                int almacenamiento = Integer.parseInt(txtAlmacenamiento.getText());
                int camaramp = Integer.parseInt(txtCamaramp.getText());
                String tarjetagrafica = txtTarjetagrafica.getText();
                int ramgb = Integer.parseInt(txtRamgb.getText());
                int cantidadcontroles = Integer.parseInt(txtCantidadcontroles.getText());

                boolean Guardar = techController.registrar_equipo(id, codigo, tipo, marca, modelo, estado, precioreparacion, tiempodias, costopiezas, tarjetagrafica, ramgb, almacenamiento, camaramp, cantidadcontroles, chkJuegoIncluido.isSelected());

                if (Guardar) {
                    txtid.clear();
                    cmbTipo.setValue(null);
                    txtCodigo.clear();
                    txtMarca.clear();
                    txtModelo.clear();
                    txtEstado.clear();
                    txtPrecioreparacion.clear();
                    txtTiempodias.clear();
                    txtCostopiezas.clear();
                    txtAlmacenamiento.clear();
                    txtCamaramp.clear();
                    txtTarjetagrafica.clear();
                    txtRamgb.clear();
                    txtCantidadcontroles.clear();
                    chkJuegoIncluido.setSelected(false);
                }
            } catch (NumberFormatException ex) {
                lblMensaje.setText("Error: formato numerico no reconocido");
            }
        });

    }

    public Scene formularioScene(){
        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(txtid, cmbTipo, txtCodigo, txtMarca, txtModelo, txtEstado, txtPrecioreparacion, txtTiempodias, txtCostopiezas, txtAlmacenamiento, txtCamaramp, txtTarjetagrafica, txtRamgb, txtCantidadcontroles, chkJuegoIncluido, btnguardar, lblMensaje);
        Scene escena = new Scene(vbox, 450, 650);
        return escena;
    }

}
