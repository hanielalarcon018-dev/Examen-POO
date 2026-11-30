package duoc.cl.examen_restaurante.dao;

import duoc.cl.examen_restaurante.conexion.ConexionBD;
import duoc.cl.examen_restaurante.model.Pedido;
import duoc.cl.examen_restaurante.model.PedidoDomicilio;
import duoc.cl.examen_restaurante.model.PedidoLlevar;
import duoc.cl.examen_restaurante.model.PedidoSalón;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoBDImp implements PedidoBD{
    List<Pedido> pedidos;
    public PedidoBDImp(){
        this.pedidos = new ArrayList<Pedido>();

    }
    @Override
    public List<Pedido> obtenerTodo() throws PersistenciaException{
        String sql = "SELECT * FROM pedido";
        try (Connection conn = ConexionBD.getConnection();
            Statement sentencia = conn.createStatement();
            ResultSet resultado = sentencia.executeQuery(sql);){
            while (resultado.next()){
                String codigo = resultado.getString("codigo");
                String nombrePlato = resultado.getString("nombre Plato");
                int precioBase = resultado.getInt("precio Base");
                int cantidadPorciones = resultado.getInt("cantidad Porciones");
                String tipoDieta = resultado.getString("cantidad Porciones");
                String estado = resultado.getString("cantidad Porciones");
                if (resultado.getString("codigo")=="SAL(salon)"){
                    int numMesa=resultado.getInt("num_mesa");
                    String zonaLocal = resultado.getString("zona_local");
                    PedidoSalón psal = new PedidoSalón(codigo,nombrePlato,precioBase,cantidadPorciones,tipoDieta,estado,numMesa,zonaLocal);
                    pedidos.add(psal);
                } else if (resultado.getString("codigo")=="LLE(llevar)"){
                    String tipoEmpaque = resultado.getString("tipo_empaque");
                    int minRetiro = resultado.getInt("minutos_retiro");
                    PedidoLlevar plle = new PedidoLlevar(codigo,nombrePlato,precioBase,cantidadPorciones,tipoDieta,estado,minRetiro,tipoEmpaque);
                    pedidos.add(plle);
                }else {
                    int envioKm = resultado.getInt("envio_km");
                    String tipoPrioridad = resultado.getString("tipo_prioridad");
                    PedidoDomicilio pdom = new PedidoDomicilio(codigo,nombrePlato,precioBase,cantidadPorciones,tipoDieta,estado,envioKm,tipoPrioridad);
                    pedidos.add(pdom);
                }
            }
            return pedidos;
        } catch (Exception e) {
            throw new PersistenciaException(e.getMessage());
        }
    }

    @Override
    public void insertar(Pedido pedido) throws PersistenciaException{
        String sql = "INSERT INTO pedido(nombrePlato,cantidadPorciones,tipoDieta,estado,numMesa," +
                "zonaLocal,tipoEmpaque,minRetiro,envioKm,tipoPrioridad) VALUES(?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql)){
            sentencia.setInt(1,1);
            sentencia.setString(2,pedido.getNombrePlato());
            sentencia.setInt(3,pedido.getCantidadPorciones());
            sentencia.setString(4, pedido.getTipoDieta());
            sentencia.setString(5, pedido.getEstado());
            if (pedido instanceof PedidoSalón){
                PedidoSalón pSAL = (PedidoSalón) pedido;
                sentencia.setInt(1,2);
                sentencia.setInt(6,pSAL.getNumMesa());
                sentencia.setString(7,pSAL.getZonaLocal());
                sentencia.setString(8,"");
                sentencia.setInt(9,0);
                sentencia.setInt(10,0);
                sentencia.setString(11,"");
            } else if (pedido instanceof PedidoLlevar){
                PedidoLlevar pLLE = (PedidoLlevar) pedido;
                sentencia.setInt(1,3);
                sentencia.setInt(6,0);
                sentencia.setString(7,"");
                sentencia.setString(8,pLLE.getTipoEmpaque());
                sentencia.setInt(9,pLLE.getMinRetiro());
                sentencia.setInt(10,0);
                sentencia.setString(11,"");
            }else {
                PedidoDomicilio pDOM = (PedidoDomicilio) pedido;
                sentencia.setInt(1,4);
                sentencia.setInt(6,0);
                sentencia.setString(7,"");
                sentencia.setString(8,"");
                sentencia.setInt(9,0);
                sentencia.setInt(10,pDOM.getEnvioKm());
                sentencia.setString(11,pDOM.getTipoPrioridad());
            }

        } catch (Exception e) {
            throw new PersistenciaException(e.getMessage());
        }

    }

    @Override
    public void actualizar(Pedido pedido) throws PersistenciaException{
        String sql = "UPDATE INTO pedido(SEL nombrePlato=?,cantidadPorciones=?,tipoDieta=?,estado=?,numMesa=?," +
                "zonaLocal=?,tipoEmpaque=?,minRetiro=?,envioKm=?,tipoPrioridad=?) WHERE codigo=?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql)){
            sentencia.setInt(1,1);
            sentencia.setString(1,pedido.getNombrePlato());
            sentencia.setInt(2,pedido.getCantidadPorciones());
            sentencia.setString(3, pedido.getTipoDieta());
            sentencia.setString(4, pedido.getEstado());
            if (pedido instanceof PedidoSalón){
                PedidoSalón pSAL = (PedidoSalón) pedido;
                sentencia.setInt(1,2);
                sentencia.setInt(5,pSAL.getNumMesa());
                sentencia.setString(6,pSAL.getZonaLocal());
                sentencia.setString(7,"");
                sentencia.setInt(8,0);
                sentencia.setInt(9,0);
                sentencia.setString(10,"");
            } else if (pedido instanceof PedidoLlevar){
                PedidoLlevar pLLE = (PedidoLlevar) pedido;
                sentencia.setInt(1,3);
                sentencia.setInt(5,0);
                sentencia.setString(6,"");
                sentencia.setString(7,pLLE.getTipoEmpaque());
                sentencia.setInt(8,pLLE.getMinRetiro());
                sentencia.setInt(9,0);
                sentencia.setString(10,"");
            }else {
                PedidoDomicilio pDOM = (PedidoDomicilio) pedido;
                sentencia.setInt(1,4);
                sentencia.setInt(5,0);
                sentencia.setString(6,"");
                sentencia.setString(7,"");
                sentencia.setInt(8,0);
                sentencia.setInt(9,pDOM.getEnvioKm());
                sentencia.setString(10,pDOM.getTipoPrioridad());
            }
            sentencia.setString(11,pedido.getCodigo());
            sentencia.execute();

        } catch (Exception e) {
            throw new PersistenciaException(e.getMessage());
        }

    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException{
        String sql = "DELETE FROM pedido WHERE codigo =?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql)){
            sentencia.setString(1,codigo);
            sentencia.execute();

        } catch (Exception e) {
            throw new PersistenciaException(e.getMessage());
        }

    }
}
