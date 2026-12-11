package com.techstore004d.et.view;

import java.util.Optional;

import com.techstore004d.et.controller.ClienteController;
import com.techstore004d.et.model.Cliente;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ClienteViewFormulario {
    private ClienteController clienteController = new ClienteController();
    private ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();
    private Cliente clienteSeleccionado;

    private TableView<Cliente> tablaClientes;
    private TextField txtId;
    private TextField txtRut;
    private TextField txtNombre;
    private TextField txtApellido;
    private TextField txtTelefono;
    private TextField txtCorreo;

    private Button btnGuardar;
    private Button btnEliminar;
    private Button btnLimpiar;
    private Label lblMensaje;

    public ClienteViewFormulario(){
        configurarFormularioCL();
    }

    private void configurarFormularioCL(){
        txtId = new TextField();
        txtId.setPromptText("ID (autogenerado al crear)");
        txtId.setEditable(false);
        txtId.setDisable(true);

        txtRut = new TextField();
        txtRut.setPromptText("RUT (ej. 12345678-9)");

        txtNombre = new TextField();
        txtNombre.setPromptText("Nombre");

        txtApellido = new TextField();
        txtApellido.setPromptText("Apellido");

        txtTelefono = new TextField();
        txtTelefono.setPromptText("Teléfono");

        txtCorreo = new TextField();
        txtCorreo.setPromptText("Correo electrónico");

        lblMensaje = new Label();

        btnGuardar = new Button("Guardar Cliente");
        btnEliminar = new Button("Eliminar Cliente");
        btnLimpiar = new Button("Nuevo / Limpiar");

        btnEliminar.setDisable(true);

        btnGuardar.setOnAction(e -> guardarOActualizarCliente());
        btnEliminar.setOnAction(e -> eliminarClienteSeleccionado());
        btnLimpiar.setOnAction(e -> limpiarFormulario());
    }

    private void configurarTabla() {
        tablaClientes = new TableView<>();

        TableColumn<Cliente, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Cliente, String> colRut = new TableColumn<>("RUT");
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));

        TableColumn<Cliente, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Cliente, String> colApellido = new TableColumn<>("Apellido");
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));

        TableColumn<Cliente, String> colTelefono = new TableColumn<>("Teléfono");
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));

        TableColumn<Cliente, String> colCorreo = new TableColumn<>("Correo");
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));

        tablaClientes.getColumns().addAll(colId, colRut, colNombre, colApellido, colTelefono, colCorreo);
        tablaClientes.setItems(listaClientes);

        // Al seleccionar una fila, carga los datos en el formulario para editar o eliminar
        tablaClientes.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (actual != null) {
                clienteSeleccionado = actual;
                txtId.setText(String.valueOf(actual.getId()));
                txtRut.setText(actual.getRut());
                txtNombre.setText(actual.getNombre());
                txtApellido.setText(actual.getApellido());
                txtTelefono.setText(actual.getTelefono());
                txtCorreo.setText(actual.getCorreo());
                btnGuardar.setText("Actualizar Cliente");
                btnEliminar.setDisable(false);
                lblMensaje.setText("Editando cliente ID: " + actual.getId());
            }
        });
    }

    private void cargarClientes() {
        listaClientes.setAll(clienteController.obtener_Clientes());
    }

    private void guardarOActualizarCliente() {
        String rut = txtRut.getText().trim();
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();

        if (rut.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            lblMensaje.setText("Error: todos los campos del cliente son obligatorios.");
            return;
        }

        boolean exito;
        if (clienteSeleccionado == null) {
            // Modo CREAR
            exito = clienteController.registrar_cliente(rut, nombre, apellido, telefono, correo);
            if (exito) {
                lblMensaje.setText("Cliente registrado correctamente.");
                cargarClientes();
                limpiarFormulario();
            } else {
                lblMensaje.setText("No se pudo registrar el cliente (verifica los datos o el RUT).");
            }
        } else {
            // Modo EDITAR
            exito = clienteController.actualizar_cliente(
                    clienteSeleccionado.getId(), rut, nombre, apellido, telefono, correo
            );
            if (exito) {
                lblMensaje.setText("Cliente actualizado correctamente.");
                cargarClientes();
                limpiarFormulario();
            } else {
                lblMensaje.setText("No se pudo actualizar el cliente.");
            }
        }
    }

    private void eliminarClienteSeleccionado() {
        if (clienteSeleccionado == null) {
            lblMensaje.setText("Selecciona un cliente de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar cliente " + clienteSeleccionado.getNombre() + " " + clienteSeleccionado.getApellido() + "?");
        confirmacion.setContentText("Esta acción eliminará el registro de la base de datos.");

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            boolean eliminado = clienteController.eliminar_cliente(clienteSeleccionado.getId());
            if (eliminado) {
                lblMensaje.setText("Cliente eliminado correctamente.");
                cargarClientes();
                limpiarFormulario();
            } else {
                lblMensaje.setText("No se pudo eliminar el cliente (puede tener dispositivos asociados).");
            }
        }
    }

    private void limpiarFormulario() {
        clienteSeleccionado = null;
        txtId.clear();
        txtRut.clear();
        txtNombre.clear();
        txtApellido.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        btnGuardar.setText("Guardar Cliente");
        btnEliminar.setDisable(true);
        tablaClientes.getSelectionModel().clearSelection();
    }

    public Scene clienteScene() {
        HBox botones = new HBox(10, btnGuardar, btnEliminar, btnLimpiar);
        VBox layout = new VBox(10,txtId, txtRut, txtNombre, txtApellido, txtTelefono, txtCorreo,botones, lblMensaje, tablaClientes);
        layout.setPadding(new Insets(12));
        return new Scene(layout, 700, 620);
    }


}
