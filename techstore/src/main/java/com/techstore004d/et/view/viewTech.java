package com.techstore004d.et.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import java.util.Optional;

import com.techstore004d.et.controller.TechController;
import com.techstore004d.et.model.Dispositivos;

public class ViewTech{
    private TableView<Dispositivos> tablaDispositivos;
    private TechController techController;
    private TextField txtbuscar;
    private ObservableList<Dispositivos> listaCompleta;
    private HBox hboxbotones;
    private Label lbldetalles;
    private Label lblMensaje;

    public ViewTech(){
        techController = new TechController();
        configurarTabla();
        lblMensaje = new Label();
        configurarbuscador();
        lbldetalles = new Label();
        cargarDispositivos();
        configurarbotones();
    }
    private void configurarTabla(){

        tablaDispositivos = new TableView<>();

        TableColumn<Dispositivos, String> coltipo = new TableColumn<>("Tipo");
        coltipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        TableColumn<Dispositivos, String> colcodigo = new TableColumn<>("Codigo");
        colcodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));

        TableColumn<Dispositivos, String> colmarca = new TableColumn<>("Marca");
        colmarca.setCellValueFactory(new PropertyValueFactory<>("marca"));

        TableColumn<Dispositivos, String> colmodelo = new TableColumn<>("Modelo");
        colmodelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));

        TableColumn<Dispositivos, String> colestado = new TableColumn<>("Estado");
        colestado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        TableColumn<Dispositivos, Integer> colprecioreparacion = new TableColumn<>("PrecioReparacion");
        colprecioreparacion.setCellValueFactory(new PropertyValueFactory<>("precioReparacion"));

        TableColumn<Dispositivos, Integer> coltiempodias = new TableColumn<>("TiempoDias");
        coltiempodias.setCellValueFactory(new PropertyValueFactory<>("tiempoDias"));

        TableColumn<Dispositivos, Integer> colcostopiezas = new TableColumn<>("CostoPieza");
        colcostopiezas.setCellValueFactory(new PropertyValueFactory<>("costoPieza"));

        TableColumn<Dispositivos, Integer> colalmacenamiento = new TableColumn<>("AlmacenamientoGB");
        colalmacenamiento.setCellValueFactory(new PropertyValueFactory<>("almacenamientoGB"));

        TableColumn<Dispositivos, Integer> colcamaramp = new TableColumn<>("CamaraMP");
        colcamaramp.setCellValueFactory(new PropertyValueFactory<>("camaraMp"));

        TableColumn<Dispositivos, String> coltarjetagrafica = new TableColumn<>("TarjetaGrafica");
        coltarjetagrafica.setCellValueFactory(new PropertyValueFactory<>("tarjetaGrafica"));

        TableColumn<Dispositivos, Integer> colramgb = new TableColumn<>("RamGB");
        colramgb.setCellValueFactory(new PropertyValueFactory<>("ramGB"));

        TableColumn<Dispositivos, Integer> colcantidadcontroles = new TableColumn<>("CantidadControles");
        colcantidadcontroles.setCellValueFactory(new PropertyValueFactory<>("cantidadControles"));

        TableColumn<Dispositivos, Boolean> coljuegoincluido = new TableColumn<>("JuegoIncluido");
        coljuegoincluido.setCellValueFactory(new PropertyValueFactory<>("juegoIncluido"));

        tablaDispositivos.getColumns().addAll(coltipo, colcodigo, colmarca, colmodelo, colestado, colprecioreparacion, coltiempodias, colcostopiezas, colalmacenamiento, colcamaramp, coltarjetagrafica, colramgb, colcantidadcontroles, coljuegoincluido);
    }
    private void configurarbuscador(){
        txtbuscar = new TextField();
        txtbuscar.setPromptText("Buscar dispositivo por codigo, marca o modelo: ");
        txtbuscar.textProperty().addListener((observable, oldvalue, newValue) -> {
            if (newValue == null || newValue.isBlank()) {
            tablaDispositivos.setItems(listaCompleta);
        }else{
            String filtro  = newValue.toLowerCase(); {
            ObservableList<Dispositivos> filtrados= FXCollections.observableArrayList();
            for (Dispositivos d : listaCompleta){
                if (d.getCodigo().toLowerCase().contains(filtro) || d.getMarca().toLowerCase().contains(filtro) || d.getModelo().toLowerCase().contains(filtro)) {
                    filtrados.add(d);
                }
            };
            tablaDispositivos.setItems(filtrados);
            }
        }
        });

    }

    private void cargarDispositivos(){
        listaCompleta = FXCollections.observableArrayList(techController.obtener_equipos());
        tablaDispositivos.setItems(listaCompleta);

        int total = listaCompleta.size();
        int recibidos = 0;
        int reparados = 0;
        int entregados = 0;
        int totalIngresos = 0;

        for (Dispositivos d : listaCompleta){
            totalIngresos += d.getPrecioReparacion();
            if ("Recibido".equalsIgnoreCase(d.getEstado())) {
                recibidos++;
            }else if ("Reparado".equalsIgnoreCase(d.getEstado())) {
                reparados++;
            }else if ("Entregado".equalsIgnoreCase(d.getEstado())) {
                entregados++;
            }
        }
        lbldetalles.setText("Total equipos: " + total + " Recibidos: " + recibidos + " Reparados: " + reparados + " Entregados: " + entregados + "Total reparaciones: $" + totalIngresos);
    }   

    private void configurarbotones(){
        Button btnnuevo = new Button("Nuevo");
        btnnuevo.setOnAction(e -> {
            TechViewFormulario form = new TechViewFormulario();
            Stage stageform = new Stage();
            stageform.setScene(form.formularioScene());
            stageform.initModality(Modality.APPLICATION_MODAL);
            stageform.setTitle("Nuevo dispositivo.");
            stageform.showAndWait();
            cargarDispositivos();
        });

        Button btneditar = new Button("Editar");
        btneditar.setOnAction(e -> {
        Dispositivos seleccionado = tablaDispositivos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert alerta  = new Alert(Alert.AlertType.WARNING);
            alerta.setContentText("Selecciona un dispositivo de la tabla para editar.");
            alerta.showAndWait();
            return;
        }
        TechViewFormulario form = new TechViewFormulario(seleccionado);
        Stage stageform = new Stage();
        stageform.initModality(Modality.APPLICATION_MODAL);
        stageform.setTitle("Editar dispositivo.");
        stageform.setScene(form.formularioScene());
        stageform.showAndWait();
        cargarDispositivos();
        });

        Button btnProblema = new Button("Ver problema");
        btnProblema.setOnAction(e -> {
        Dispositivos dispositivo = tablaDispositivos.getSelectionModel().getSelectedItem();
        if (dispositivo == null) {
            lblMensaje.setText("Selecciona un dispositivo");
            return;}  
        String estado = dispositivo.getEstado() != null ? dispositivo.getEstado().trim().toLowerCase() : "";
        if (estado.equals("entregado") || estado.equals("reparado")){
            lblMensaje.setText("Dispositivo " + dispositivo.getEstado());
            return;
        }
        lblMensaje.setText(dispositivo.obtener_descripcion());
        });

        Button btneliminar = new Button("Eliminar");
        btneliminar.setOnAction(e -> {
        Dispositivos seleccionado = tablaDispositivos.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setContentText("Debes seleccionar un registro de dispositivo.");
                alerta.showAndWait();
                return;
            }else{
                Alert confirmar = new Alert(Alert.AlertType.CONFIRMATION);
                confirmar.setContentText("¿Quieres eliminar este dispositivo?" + seleccionado.getCodigo() + "?");
                Optional<ButtonType> respuesta = confirmar.showAndWait();
                if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
                    techController.eliminar_equipo(seleccionado.getId());
                    cargarDispositivos();
                }
            }
        });

        hboxbotones = new HBox(10);
        hboxbotones.getChildren().addAll(btnnuevo, btneditar, btneliminar,btnProblema);
    }

    public Scene dispositivosScene(){
        VBox contenedor = new VBox(10, txtbuscar, hboxbotones, tablaDispositivos,lbldetalles,lblMensaje);

        Scene escena = new Scene(contenedor, 800, 600);

        return escena;
    }


}