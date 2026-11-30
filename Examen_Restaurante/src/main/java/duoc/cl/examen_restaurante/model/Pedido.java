package duoc.cl.examen_restaurante.model;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public abstract class Pedido {

    private static int contXpedido = 1;
    private String codigo;
    private String nombrePlato;
    private int precioBase;
    private int cantidadPorciones;
    private String tipoDieta;
    private String estado;


    public Pedido(String codigo, String nombrePlato, int precioBase, int cantidadPorciones, String tipoDieta, String estado) {
        setCodigo(codigo);
        setNombrePlato(nombrePlato);
        setPrecioBase(precioBase);
        setCantidadPorciones(cantidadPorciones);
        setTipoDieta(tipoDieta);
        setEstado(estado);
    }
    public static String generar_codigo (String seleccion){
        String cod_nuevo = seleccion+ " - "+contXpedido;
        contXpedido++;
        return cod_nuevo;

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo==null){
            throw new IllegalArgumentException("El codigo no puede esatr vacio, Seleccione el codigo");
        }
        this.codigo = codigo;
    }
    public static List<String> getTipoPedidosPermitidos(){
        return List.of("SAL(salon)","LLE(llevar)","DOM(domicilio)");
    }

    public String getNombrePlato() {
        return nombrePlato;
    }

    public void setNombrePlato(String nombrePlato) {
        if (nombrePlato==null){
            throw new IllegalArgumentException("El nombre del plato no puede estar vacio");
        }
        this.nombrePlato = nombrePlato;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(int precioBase) {
        if (precioBase < 2500 || precioBase >80000){
            throw new IllegalArgumentException("El precio debe de ser entre 2500 y 80000");
        }
        this.precioBase = precioBase;
    }

    public int getCantidadPorciones() {
        return cantidadPorciones;
    }

    public void setCantidadPorciones(int cantidadPorciones) {
        if (cantidadPorciones < 1 || cantidadPorciones > 15){
            throw new IllegalArgumentException("La cantidad de porciones debe de ser entre 1 y 15");
        }
        this.cantidadPorciones = cantidadPorciones;
    }

    public String getTipoDieta() {
        return tipoDieta;
    }

    public void setTipoDieta(String tipoDieta) {
        if (tipoDieta == null){
            throw new IllegalArgumentException("No puede estar vacio, Seleccione el tipo de Dieta");
        }
        this.tipoDieta = tipoDieta;
    }
    public static List<String> gettipoDieta(){
        return List.of("Regular", "Vegetariano", "Sin Gluten");
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null){
            throw new IllegalArgumentException("Seleccione el estado del pedido");
        }
        this.estado = estado;
    }

    public static List<String> getEstadosPermitidos(){
        return List.of("Recibido","En preparación ","Listo ","Entregado");
    }
    public abstract double calcularCostoPedido();

}
