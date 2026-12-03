package duoc.cl.examen_restaurante.controller;

import duoc.cl.examen_restaurante.dao.PedidoBD;
import duoc.cl.examen_restaurante.dao.PedidoBDImp;
import duoc.cl.examen_restaurante.dao.PersistenciaException;
import duoc.cl.examen_restaurante.model.*;
import javafx.beans.property.ReadOnlyDoubleWrapper;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class HelloController {

    private final PedidoBD bd = new PedidoBDImp();
    private Pedido pedidoSeleccionado;

    @FXML private TextField txtNombrePlato;
    @FXML private TextField txtPrecioBase;
    @FXML private TextField txtPorciones;
    @FXML private ComboBox<String> cmbTipoDieta;
    @FXML private ComboBox<String> cmbTipoEstado;
    @FXML private ComboBox<String> cmbTipoPedido;
    @FXML private VBox panelSalon;
    @FXML private TextField txtnumMesa;
    @FXML private ComboBox<String> cmbTipoZonaLocal;
    @FXML private VBox panelADomicilio;
    @FXML private TextField txtenvioKm;
    @FXML private ComboBox<String> cmbTipoPrioridad;
    @FXML private VBox panelLlevar;
    @FXML private TextField txtminRetiro;
    @FXML private ComboBox<String> cmbTipoEmpaque;
    @FXML private TableView<Pedido> tablaPedidos;
    @FXML private TableColumn<Pedido, String> colCodigo;
    @FXML private TableColumn<Pedido, String> colNombrePlato;
    @FXML private TableColumn<Pedido, Number> colTiempo;
    @FXML private TableColumn<Pedido, Number> colCosto;
    @FXML private TableColumn<Pedido, Number> colPorciones;
    @FXML private TableColumn<Pedido, String> colEstado;
    @FXML private TableColumn<Pedido, String> colNombre;
    @FXML private Label lblmensaje;
    @FXML private TextField txtNombreCliente;
    @FXML private TextField txtRut;
    @FXML private TextField txtTelefono;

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
        colNombre.setCellValueFactory(f -> new ReadOnlyStringWrapper(f.getValue().getNombreCliente()));
        tablaPedidos.setPlaceholder(new Label("Aún no hay pedidos registrados"));

        // Cargar datos en el formulario al seleccionar una fila
        tablaPedidos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, nuevo) -> {
            if (nuevo != null) {
                cargarEnFormulario(nuevo);
            }
        });

        limpiarFormulario();
        cargarTabla();
    }

    private void cargarTabla() {
        try {
            tablaPedidos.setItems(FXCollections.observableArrayList(bd.obtenerTodo()));
        } catch (PersistenciaException e) {
            mostrarError("No se pudieron cargar los pedidos: " + e.getMessage());
        }
    }

    @FXML
    private void registrar() {
        try {
            Pedido pedido = capturarOpciones(null);
            bd.insertar(pedido);
            cargarTabla();
            limpiarFormulario();
            mostrarExito("Pedido registrado correctamente.");
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void actualizar() {
        if (pedidoSeleccionado == null) {
            mostrarError("Seleccione un pedido de la tabla para actualizar.");
            return;
        }
        try {
            Pedido pedidoActualizado = capturarOpciones(pedidoSeleccionado.getCodigo());
            bd.actualizar(pedidoActualizado);
            cargarTabla();
            limpiarFormulario();
            mostrarExito("Pedido actualizado correctamente.");
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void eliminar() {
        Pedido seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un pedido de la tabla para eliminar.");
            return;
        }
        try {
            bd.eliminar(seleccionado.getCodigo());
            cargarTabla();
            limpiarFormulario();
            mostrarExito("Pedido eliminado correctamente.");
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private void cargarEnFormulario(Pedido p) {
        pedidoSeleccionado = p;
        txtNombreCliente.setText(p.getNombreCliente());
        txtRut.setText(String.valueOf(p.getRut()));
        txtTelefono.setText(String.valueOf(p.getTelfono()));
        txtNombrePlato.setText(p.getNombrePlato());
        txtPrecioBase.setText(String.valueOf(p.getPrecioBase()));
        txtPorciones.setText(String.valueOf(p.getCantidadPorciones()));
        cmbTipoDieta.setValue(p.getTipoDieta());
        cmbTipoEstado.setValue(p.getEstado());

        if (p instanceof PedidoSalón ps) {
            cmbTipoPedido.setValue("SAL");
            txtnumMesa.setText(String.valueOf(ps.getNumMesa()));
            cmbTipoZonaLocal.setValue(ps.getZonaLocal());
        } else if (p instanceof PedidoLlevar pl) {
            cmbTipoPedido.setValue("LLE");
            txtminRetiro.setText(String.valueOf(pl.getMinRetiro()));
            cmbTipoEmpaque.setValue(pl.getTipoEmpaque());
        } else if (p instanceof PedidoDomicilio pd) {
            cmbTipoPedido.setValue("DOM");
            txtenvioKm.setText(String.valueOf(pd.getEnvioKm()));
            cmbTipoPrioridad.setValue(pd.getTipoPrioridad());
        }

        cmbTipoPedido.setDisable(true);
        actualizarCampos();
        mostrarInfo("Editando pedido: " + p.getCodigo());
    }

    public Pedido capturarOpciones(String codigoExistente) {
        String nbrNuevo = txtNombreCliente.getText();
        if (nbrNuevo==null){
            throw new IllegalArgumentException("El nombre de cliente no puede estar vacio ");
        }
        String rut = txtRut.getText();
        if (rut==null){
            throw new IllegalArgumentException("El rut no puede estar vacio ");
        }
        int telefono = leerEntero(txtTelefono.getText(), "El telefono no puede estar vacio");

        String tpPedido = cmbTipoPedido.getValue();
        if (tpPedido == null) {
            throw new IllegalArgumentException("Seleccione el tipo de Pedido.");
        }
        String tpDieta = cmbTipoDieta.getValue();
        if (tpDieta == null) {
            throw new IllegalArgumentException("Seleccione el tipo de Dieta.");
        }
        String tpEstado = cmbTipoEstado.getValue();
        if (tpEstado == null) {
            throw new IllegalArgumentException("Seleccione el Estado del pedido.");
        }
        String nomPlato = txtNombrePlato.getText();
        if (nomPlato == null){
            throw new IllegalArgumentException("Ingrese el nombre del Plato");
        }
        int precioBs = leerEntero(txtPrecioBase.getText(), "El precio base debe ser un número entero Y NO PUEDE ESTAR VACIO.");
        int cantidadPcnes = leerEntero(txtPorciones.getText(), "La porción debe ser un número entero. Y NO PUEDE ESTAR VACIO");

        String codigo = (codigoExistente != null) ? codigoExistente : Pedido.generar_codigo(tpPedido);
        if (tpPedido.equals("SAL")) {
            return new PedidoSalón(codigo, nomPlato,precioBs, cantidadPcnes, tpDieta, tpEstado, nbrNuevo, rut, telefono,
                    leerEntero(txtnumMesa.getText(), "El número de mesa debe ser un número entero."),
                    cmbTipoZonaLocal.getValue());
        } else if (tpPedido.equals("LLE")) {
            return new PedidoLlevar(codigo, nomPlato, precioBs, cantidadPcnes, tpDieta, tpEstado, nbrNuevo, rut, telefono,
                    cmbTipoEmpaque.getValue(), leerEntero(txtminRetiro.getText(), "Los minutos para el retiro deben ser un número entero."));
        } else {
            return new PedidoDomicilio(codigo, nomPlato, precioBs, cantidadPcnes, tpDieta, tpEstado, nbrNuevo, rut, telefono,
                    leerEntero(txtenvioKm.getText(), "Los kilómetros para el envío deben ser un número entero."),
                    cmbTipoPrioridad.getValue());
        }
    }


    private int leerEntero(String texto, String mostrarMensaje) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mostrarMensaje);
        }
    }

    @FXML
    public void actualizarCampos() {
        String tipoPedido = cmbTipoPedido.getValue();

        if (tipoPedido == null) {
            panelSalon.setDisable(true);
            panelLlevar.setDisable(true);
            panelADomicilio.setDisable(true);
        } else if (tipoPedido.equals("SAL")) {
            panelSalon.setDisable(false);
            panelLlevar.setDisable(true);
            panelADomicilio.setDisable(true);
        } else if (tipoPedido.equals("LLE")) {
            panelSalon.setDisable(true);
            panelLlevar.setDisable(false);
            panelADomicilio.setDisable(true);
        } else {
            panelSalon.setDisable(true);
            panelLlevar.setDisable(true);
            panelADomicilio.setDisable(false);
        }
    }

    @FXML
    private void limpiarFormulario() {
        pedidoSeleccionado = null;
        cmbTipoPedido.setDisable(false);
        cmbTipoPedido.setValue(null);
        cmbTipoDieta.setValue(null);
        cmbTipoEstado.setValue(null);
        cmbTipoZonaLocal.setValue(null);
        cmbTipoEmpaque.setValue(null);
        cmbTipoPrioridad.setValue(null);
        txtNombreCliente.clear();
        txtRut.clear();
        txtTelefono.clear();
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
        System.out.println("MENSAJE: " + mensaje);
        if (lblmensaje != null) {
            lblmensaje.setStyle("-fx-padding: 8 10 8 10; -fx-background-color: " + fondo
                    + "; -fx-border-color: " + borde + "; -fx-text-fill: " + texto + ";");
            lblmensaje.setText(mensaje);
        }
    }}
