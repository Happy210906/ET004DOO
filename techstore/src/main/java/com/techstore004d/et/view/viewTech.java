package com.techstore004d.et.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;

import com.techstore004d.et.controller.TechController;
import com.techstore004d.et.model.Dispositivos;

public class ViewTech{
    private TableView<Dispositivos> tablaDispositivos;
    private TechController techController;
    TextField txtbuscar;

    public ViewTech(){
        techController = new TechController();
        configurarTabla();
        cargarDispositivos();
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

    private void cargarDispositivos(){
        ObservableList<Dispositivos> dispositivos = FXCollections.observableArrayList(techController.obtener_equipos());

        tablaDispositivos.setItems(dispositivos);
    }

    public Scene dispositivosScene(){
        VBox contenedor = new VBox(tablaDispositivos);

        Scene escena = new Scene(contenedor, 800, 600);

        return escena;
    }
}
