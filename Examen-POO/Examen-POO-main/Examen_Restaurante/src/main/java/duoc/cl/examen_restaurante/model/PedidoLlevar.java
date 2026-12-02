package duoc.cl.examen_restaurante.model;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class PedidoLlevar extends Pedido implements Comandable{
    private static final double COSTO_TERMICO= 1000;
    private static final double COSTO_BIODEGRADABLE=1500;
    private String tipoEmpaque;
    private int minRetiro;

    public PedidoLlevar(String codigo, String nombrePlato, int precioBase, int cantidadPorciones,
                        String tipoDieta, String estado, String nombreCliente, int rut, int telfono, String tipoEmpaque, int minRetiro) {
        super(codigo, nombrePlato, precioBase, cantidadPorciones, tipoDieta, estado, nombreCliente, rut, telfono);
        setTipoEmpaque(tipoEmpaque);
        setMinRetiro(minRetiro);
    }

    public String getTipoEmpaque() {
        return tipoEmpaque;
    }

    public void setTipoEmpaque(String tipoEmpaque) {
        if (tipoEmpaque==null || tipoEmpaque.isEmpty()){
            throw new IllegalArgumentException("El tipo de empaque no puede estar vacio");
        }
        this.tipoEmpaque = tipoEmpaque;
    }
    public static List<String> getTipoEmpaquesPermitidos(){
        return List.of("Estandar","Termico", "Biodegradable");
    }

    public int getMinRetiro() {
        return minRetiro;
    }

    public void setMinRetiro(int minRetiro) {
        if (minRetiro < 10 || minRetiro>90){
            throw new IllegalArgumentException("El minuto tien que ser entre 10 y 90");
        }
        this.minRetiro = minRetiro;
    }

    @Override
    public int calcularTiempoEstimado() {
        return getMinRetiro();
    }

    @Override
    public String generarResumenComanda() {
        return "Codigo: "+getCodigo()+"\n"+
                "Nombre:"+getNombreCliente()+
                "Tipo de Empaque: "+ getTipoEmpaque()+"\n"+
                "Plato: "+ getNombrePlato()+" por"+ getCantidadPorciones()+" Porciones"+"\n"+
                "Tipo de Dieta: "+ gettipoDieta()+"\n"+
                "Tiempo estimado: "+ calcularTiempoEstimado()+" Minutos ";
    }

    @Override
    public double calcularCostoPedido() {
        double costoBase= getPrecioBase()*getCantidadPorciones();
        if (getTipoEmpaque().equals("Termico")){
            return costoBase +COSTO_TERMICO;
        } else if (getTipoEmpaque().equals("Biodegradable")){
            return costoBase+COSTO_BIODEGRADABLE;
        } else {
            return costoBase;
        }
    }
}
