package duoc.cl.examen_restaurante.model;
import java.util.List;


public abstract class Pedido {

    private static int contXpedido = 1;
    private String codigo;
    private String nombrePlato;
    private int precioBase;
    private int cantidadPorciones;
    private String tipoDieta;
    private String estado;
    private String nombreCliente;
    private String rut;
    private int telfono;

    public Pedido(String codigo, String nombrePlato, int precioBase, int cantidadPorciones, String tipoDieta, String estado, String nombreCliente, String rut, int telfono) {
        setCodigo(codigo);
        setNombrePlato(nombrePlato);
        setPrecioBase(precioBase);
        setCantidadPorciones(cantidadPorciones);
        setTipoDieta(tipoDieta);
        setEstado(estado);
        setNombreCliente(nombreCliente);
        setRut(rut);
        setTelfono(telfono);
    }

    public static String generar_codigo(String seleccion) {
        String cod_nuevo = seleccion + " - " + contXpedido;
        contXpedido++;
        return cod_nuevo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede estar vacío. Seleccione el código.");
        }
        this.codigo = codigo;
    }

    public static List<String> getTipoPedidosPermitidos() {
        return List.of("SAL", "LLE", "DOM");
    }

    public String getNombrePlato() {
        return nombrePlato;
    }

    public void setNombrePlato(String nombrePlato) {
        if (nombrePlato == null || nombrePlato.isBlank()) {
            throw new IllegalArgumentException("El nombre del plato no puede estar vacío.");
        }
        this.nombrePlato = nombrePlato;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(int precioBase) {
        if (precioBase < 2500 || precioBase > 80000) {
            throw new IllegalArgumentException("El precio debe ser entre 2500 y 80000.");
        }
        this.precioBase = precioBase;
    }

    public int getCantidadPorciones() {
        return cantidadPorciones;
    }

    public void setCantidadPorciones(int cantidadPorciones) {
        if (cantidadPorciones < 1 || cantidadPorciones > 15) {
            throw new IllegalArgumentException("La cantidad de porciones debe ser entre 1 y 15.");
        }
        this.cantidadPorciones = cantidadPorciones;
    }

    public String getTipoDieta() {
        return tipoDieta;
    }

    public void setTipoDieta(String tipoDieta) {
        if (tipoDieta == null || tipoDieta.isBlank()) {
            throw new IllegalArgumentException("No puede estar vacío. Seleccione el tipo de dieta.");
        }
        this.tipoDieta = tipoDieta;
    }

    public static List<String> gettipoDieta() {
        return List.of("Regular", "Vegetariano", "Sin Gluten");
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException("Seleccione el estado del pedido.");
        }
        this.estado = estado;
    }

    public static List<String> getEstadosPermitidos() {
        return List.of("Recibido", "En preparación", "Listo", "Entregado");
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        if (nombreCliente==null){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombreCliente = nombreCliente;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut==null){
            throw new IllegalArgumentException("el rut no puede estar vacio");
        }
        String rutLimpio = rut.trim();
        if(rutLimpio.length()!=9){
            throw new IllegalArgumentException("El rut debe tener 9 digitos");
        }
        this.rut = rut;
    }

    public int getTelfono() {
        return telfono;
    }

    public void setTelfono(int telfono) {
        if (telfono<10){
            throw new IllegalArgumentException("El telefono no puede estar vacio");
        }
        this.telfono = telfono;
    }

    public abstract double calcularCostoPedido();
}
