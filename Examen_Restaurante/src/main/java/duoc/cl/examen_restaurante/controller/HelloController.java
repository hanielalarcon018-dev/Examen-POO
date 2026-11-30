package duoc.cl.examen_restaurante.controller;

import duoc.cl.examen_restaurante.dao.PedidoBD;
import duoc.cl.examen_restaurante.dao.PedidoBDImp;
import duoc.cl.examen_restaurante.model.*;
import javafx.beans.property.ReadOnlyDoubleWrapper;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.adapter.ReadOnlyJavaBeanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;


public class HelloController {

    private PedidoBD bd = new PedidoBDImp();

    @FXML
    private TextField txtNombrePlato;
    @FXML
    private TextField txtPrecioBase;
    @FXML
    private TextField txtPorciones;
    @FXML
    private ComboBox<String> cmbTipoDieta;
    @FXML
    private ComboBox<String> cmbTipoEstado;
    @FXML
    private ComboBox<String> cmbTipoPedido;
    @FXML
    private VBox panelSalon;
    @FXML
    private TextField txtnumMesa;
    @FXML
    private ComboBox<String> cmbTipoZonaLocal;
    @FXML
    private VBox panelADomicilio;
    @FXML
    private TextField txtenvioKm;
    @FXML
    private ComboBox<String> cmbTipoPrioridad;
    @FXML
    private VBox panelLlevar;
    @FXML
    private TextField txtminRetiro;
    @FXML
    private ComboBox<String> cmbTipoEmpaque;
    @FXML
    private TableView<Pedido> tablaPedidos;
    @FXML
    private TableColumn<Pedido, String> colCodigo;
    @FXML
    private TableColumn<Pedido, String> colNombrePlato;
    @FXML
    private TableColumn<Pedido, Number> colTiempo;
    @FXML
    private TableColumn<Pedido, Number> colCosto;
    @FXML
    private TableColumn<Pedido, Number> colPorciones;
    @FXML
    private TableColumn<Pedido, String> colEstado;
    @FXML
    private Label lblmensaje;


    @FXML
    public void initialize() {
        cmbTipoPedido.getItems().setAll(Pedido.getTipoPedidosPermitidos());
        cmbTipoDieta.getItems().setAll(Pedido.gettipoDieta());
        cmbTipoZonaLocal.getItems().setAll(PedidoSalón.getzonalLocalesPermitidas());
        cmbTipoPrioridad.getItems().setAll(PedidoDomicilio.gettipoPrioridadesPermitidas());
        cmbTipoEstado.getItems().setAll(Pedido.getEstadosPermitidos());
        cmbTipoEmpaque.getItems().setAll(PedidoLlevar.getTipoEmpaquesPermitidos());
        colCodigo.setCellValueFactory(f -> new ReadOnlyStringWrapper(f.getValue().getCodigo()));
        colNombrePlato.setCellValueFactory(f -> new ReadOnlyStringWrapper(f.getValue().getNombrePlato()));
        colPorciones.setCellValueFactory(f -> new ReadOnlyIntegerWrapper(f.getValue().getCantidadPorciones()));
        colTiempo.setCellValueFactory(f -> new ReadOnlyIntegerWrapper(((Comandable) f.getValue()).calcularTiempoEstimado()));
        colCosto.setCellValueFactory(f -> new ReadOnlyDoubleWrapper(f.getValue().calcularCostoPedido()));
        colEstado.setCellValueFactory(f -> new ReadOnlyStringWrapper(f.getValue().getEstado()));
        tablaPedidos.setPlaceholder(new Label("Aun no hay pedidos registrados"));
        limpiarFormulario();
        actualizarCampos();

    }

    private void registrar() {
        Pedido pedido;
        try {
            pedido = capturarOpciones();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }
    }



    public Pedido capturarOpciones() {
        String tpPedido = cmbTipoPedido.getValue();
        if (tpPedido == null) {
            throw new IllegalArgumentException("Seleccione el tipo de Pedido");
        }
        String nomPlanto = txtNombrePlato.getText();
        int precioBs = leerEntero(txtPrecioBase.getText(), "El precio Base debe ser un numero entero ");
        int cantidadPcnes = leerEntero(txtPorciones.getText(), "La porcion debe ser un numero entero ");
        String tpDieta = cmbTipoDieta.getValue();
        if (tpDieta == null) {
            throw new IllegalArgumentException("Seleccione el tipo de Dieta");
        }
        String tpEstado = cmbTipoEstado.getValue();
        if (tpEstado == null) {
            throw new IllegalArgumentException("Seleccione el Estado del pedido");
        }
        String nuevo_cod = Pedido.generarcodigo(tpPedido);
        if (tpPedido.equals("SAL(salon)")) {
            return new PedidoSalón(nuevo_cod, nomPlanto, precioBs, cantidadPcnes, tpDieta, tpEstado,
                    leerEntero(txtnumMesa.getText(), "El numero de mesa debe ser un numero entero"), cmbTipoZonaLocal.getValue());
        } else if (tpPedido.equals("Lle(llevar)")) {
            return new PedidoLlevar(nuevo_cod, nomPlanto, precioBs, cantidadPcnes, tpDieta, tpEstado,leerEntero(txtenvioKm.getText(), "Los kilometros para el envio bede de ser un numero entero"),cmbTipoEmpaque.getValue());
        }else {
            return new PedidoDomicilio(nuevo_cod, nomPlanto, precioBs, cantidadPcnes, tpDieta, tpEstado,leerEntero(txtminRetiro.getText(), "Los minuto paar el retiro tiene deb ser un numero entero"),cmbTipoPrioridad.getValue());
        }
    }

    private int leerEntero (String texto, String mostrarmesaje){
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mostrarmesaje);
        }
    }

    //habilitar los contenedores
    public void actualizarCampos () {
        String tipoPedido = cmbTipoPedido.getValue();

        if (tipoPedido == null) {
            panelSalon.setDisable(true);
            panelLlevar.setDisable(true);
            panelADomicilio.setDisable(true);
            return;
        }else if (tipoPedido.equals("SAL(salon)")) {
            panelSalon.setDisable(false);
            panelLlevar.setDisable(true);
            panelADomicilio.setDisable(true);
        } else if (tipoPedido.equals("LLE(llevar)")) {
            panelSalon.setDisable(true);
            panelLlevar.setDisable(false);
            panelADomicilio.setDisable(true);
        } else {
            panelSalon.setDisable(true);
            panelLlevar.setDisable(true);
            panelADomicilio.setDisable(false);
        }
    }
    private void limpiarFormulario() {
        cmbTipoPedido.setDisable(false);
        txtNombrePlato.clear();
        txtPrecioBase.clear();
        txtenvioKm.clear();
        txtminRetiro.clear();
        txtnumMesa.clear();
        txtPorciones.clear();
        actualizarCampos();
        tablaPedidos.getSelectionModel().clearSelection();
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje, "#eef5ec", "#a9cfa1", "#1e4620");
    }

    private void mostrarInfo(String mensaje) {
        mostrarMensaje(mensaje, "#eef3f8", "#a8c1d9", "#1f3a56");
    }

    private void mostrarError(String mensaje) {
        mostrarMensaje(mensaje, "#fbeeee", "#e0a3a3", "#8a1f1f");
    }

    private void mostrarMensaje(String mensaje, String fondo, String borde, String texto) {
        lblmensaje.setStyle("-fx-padding: 8 10 8 10; -fx-background-color: " + fondo
                + "; -fx-border-color: " + borde + "; -fx-text-fill: " + texto + ";");
        lblmensaje.setText(mensaje);
    }
}
