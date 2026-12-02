package duoc.cl.examen_restaurante.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PedidoSalón extends Pedido implements Comandable{
    private static final double PROPINA = 0.10;
    private static final int COSTO_ADICIONAL = 3000;
    private int numMesa;
    private String zonaLocal;


    public PedidoSalón(String codigo, String nombrePlato, int precioBase, int cantidadPorciones,
                       String tipoDieta, String estado, String nombreCliente, int rut, int telfono, int numMesa, String zonaLocal) {
        super(codigo, nombrePlato, precioBase, cantidadPorciones, tipoDieta, estado, nombreCliente, rut, telfono);
        setNumMesa(numMesa);
        setZonaLocal(zonaLocal);
    }

    public int getNumMesa() {
        return numMesa;
    }

    public void setNumMesa(int numMesa) {
        if (numMesa < 1 || numMesa >30){
            throw new IllegalArgumentException("El numero de mesa de ser entre el 1 y 30 ");
        }
        this.numMesa = numMesa;
    }

    public String getZonaLocal() {
        return zonaLocal;
    }

    public void setZonaLocal(String zonaLocal) {
        if (zonaLocal == null){
            throw new IllegalArgumentException("La zona local no puede estar vacia, selecciones una de las opciones");
        }
        this.zonaLocal = zonaLocal;
    }
    public static List<String> getzonalLocalesPermitidas(){
        return List.of("Salon Principal", "Terraza", "Privado");
    }



    @Override
    public int calcularTiempoEstimado() {
        int tiempoBase=12;
        int tiempoPorciones= getCantidadPorciones()*4;
        int tiempoAdicinalPrivado = getZonaLocal().equals("Privado") ? 3 : 0;
        return tiempoBase + tiempoPorciones + tiempoAdicinalPrivado;
    }
    @Override
    public String generarResumenComanda() {
        return "Codigo: "+getCodigo()+
                "Nombre:"+getNombreCliente()+
                "Mesa: "+getNumMesa()+"("+ getZonaLocal()+")"+
                "Plato: "+ getNombrePlato()+ " por "+getCantidadPorciones()+"Porciones"+
                "Tipo Dieta: "+ getTipoDieta()+
                "Tiempo estimado: "+calcularTiempoEstimado()+"minutos";
    }
    @Override
    public double calcularCostoPedido() {
        double costoBase = getPrecioBase() * getCantidadPorciones();
        double precioTotal = getZonaLocal().equals("Privado") ? costoBase+(PROPINA+COSTO_ADICIONAL) : costoBase;
        return precioTotal;
    }
}
