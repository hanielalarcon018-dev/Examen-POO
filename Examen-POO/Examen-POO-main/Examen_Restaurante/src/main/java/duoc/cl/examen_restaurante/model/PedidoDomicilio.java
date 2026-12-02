package duoc.cl.examen_restaurante.model;

import java.util.Arrays;
import java.util.List;

public class PedidoDomicilio extends Pedido implements Comandable{
    private static final int TARIFA_BASE = 1500;
    private static final int COSTO_x_KM = 400;
    private static final int COSTO_EXPRESS = 2000;
    private int envioKm;
    private String tipoPrioridad;

    public PedidoDomicilio(String codigo, String nombrePlato, int precioBase, int cantidadPorciones, String tipoDieta, String estado,
                           String nombreCliente, int rut, int telfono, int envioKm, String tipoPrioridad) {
        super(codigo, nombrePlato, precioBase, cantidadPorciones, tipoDieta, estado, nombreCliente, rut, telfono);
        setEnvioKm(envioKm);
        setTipoPrioridad(tipoPrioridad);
    }

    public int getEnvioKm() {
        return envioKm;
    }

    public void setEnvioKm(int envioKm) {
        if (envioKm <1 || envioKm >15){
            throw new IllegalArgumentException("El envio tiene que ser entre 1 a 15 Km");
        }
        this.envioKm = envioKm;
    }

    public String getTipoPrioridad() {
        return tipoPrioridad;
    }

    public void setTipoPrioridad(String tipoPrioridad) {
        if (tipoPrioridad==null){
            throw new IllegalArgumentException("La prioridad no puede estar Vacia, Ingrese su Prioridad");
        }
        this.tipoPrioridad = tipoPrioridad;
    }

    public static List<String> gettipoPrioridadesPermitidas() {
        return List.of("Normal","Express");
    }

    @Override
    public int calcularTiempoEstimado() {
        int tiempoBase = 15;
        int tiempoKm= 4;
        int tiempoPrioridad = getTipoPrioridad().equals("Express") ? -7 : 7;
        return tiempoBase + tiempoKm +tiempoPrioridad;
    }

    @Override
    public String generarResumenComanda() {
        return "Codigo: "+ getCodigo()+"\n"+
                "Nombre:"+ getNombreCliente()+
                "Modalidad: a Domicilio"+getTipoPrioridad()+" y"+ getEnvioKm()+"Km \n"+
                "Plato:"+ getNombrePlato()+" por"+ getCantidadPorciones()+"Porciones \n"+
                "Tipo Dieta: "+ gettipoDieta()+"\n"+
                "Tiempo Estimado: "+calcularTiempoEstimado();
    }

    @Override
    public double calcularCostoPedido() {
        int costoBase = getPrecioBase()* getCantidadPorciones();
        int costoKm = COSTO_x_KM * getEnvioKm();
        int precioTotal = getTipoPrioridad().equals("Express") ? costoBase + TARIFA_BASE + costoKm + COSTO_EXPRESS : costoBase + TARIFA_BASE + costoKm;
        return precioTotal;
    }
}
