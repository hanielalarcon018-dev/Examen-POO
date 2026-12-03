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
                String nombre = resultado.getString("nombre_cliente");
                String rut = resultado.getString("rut");
                int telefono = resultado.getInt("cantidad telefono");
                if (resultado.getString("codigo")=="SAL"){
                    int numMesa=resultado.getInt("num_mesa");
                    String zonaLocal = resultado.getString("zona_local");
                    PedidoSalón psal = new PedidoSalón(codigo,nombrePlato,precioBase,cantidadPorciones,tipoDieta,estado,nombre,rut,telefono,numMesa,zonaLocal);
                    pedidos.add(psal);
                } else if (resultado.getString("codigo")=="LLE"){
                    String tipoEmpaque = resultado.getString("tipo_empaque");
                    int minRetiro = resultado.getInt("minutos_retiro");
                    PedidoLlevar plle = new PedidoLlevar(codigo,nombrePlato,precioBase,cantidadPorciones,tipoDieta,estado,nombre,rut,telefono,tipoEmpaque,minRetiro);
                    pedidos.add(plle);
                }else {
                    int envioKm = resultado.getInt("envio_km");
                    String tipoPrioridad = resultado.getString("tipo_prioridad");
                    PedidoDomicilio pdom = new PedidoDomicilio(codigo,nombrePlato,precioBase,cantidadPorciones,tipoDieta,estado,nombre,rut,telefono,envioKm,tipoPrioridad);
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
        String sql = "INSERT INTO pedido(nombrePlato,cantidadPorciones,tipoDieta,estado,numMesa,nombre,rut,telefono," +
                "zonaLocal,tipoEmpaque,minRetiro,envioKm,tipoPrioridad) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql)){
            sentencia.setInt(1,1);
            sentencia.setString(1,pedido.getNombrePlato());
            sentencia.setInt(2,pedido.getCantidadPorciones());
            sentencia.setString(3, pedido.getTipoDieta());
            sentencia.setString(4, pedido.getEstado());
            sentencia.setString(5, pedido.getNombreCliente());
            sentencia.setString(6,pedido.getRut());
            sentencia.setInt(7,pedido.getTelfono());
            if (pedido instanceof PedidoSalón){
                PedidoSalón pSAL = (PedidoSalón) pedido;
                sentencia.setInt(8,pSAL.getNumMesa());
                sentencia.setString(9,pSAL.getZonaLocal());
                sentencia.setString(10,"");
                sentencia.setInt(11,0);
                sentencia.setInt(12,0);
                sentencia.setString(13,"");
            } else if (pedido instanceof PedidoLlevar){
                PedidoLlevar pLLE = (PedidoLlevar) pedido;
                sentencia.setInt(8,0);
                sentencia.setString(9,"");
                sentencia.setString(10,pLLE.getTipoEmpaque());
                sentencia.setInt(11,pLLE.getMinRetiro());
                sentencia.setInt(12,0);
                sentencia.setString(13,"");
            }else {
                PedidoDomicilio pDOM = (PedidoDomicilio) pedido;
                sentencia.setInt(8,0);
                sentencia.setString(9,"");
                sentencia.setString(10,"");
                sentencia.setInt(11,0);
                sentencia.setInt(12,pDOM.getEnvioKm());
                sentencia.setString(13,pDOM.getTipoPrioridad());
            }
            sentencia.executeUpdate();

        } catch (Exception e) {
            throw new PersistenciaException(e.getMessage());
        }

    }

    @Override
    public void actualizar(Pedido pedido) throws PersistenciaException{
        String sql = "UPDATE pedido SEL nombrePlato=?,cantidadPorciones=?,tipoDieta=?,estado=?,nombre=?,rut=?,telefono=?,numMesa=?," +
                "zonaLocal=?,tipoEmpaque=?,minRetiro=?,envioKm=?,tipoPrioridad=? WHERE codigo=?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql)){
            sentencia.setString(1,pedido.getNombrePlato());
            sentencia.setInt(2,pedido.getCantidadPorciones());
            sentencia.setString(3, pedido.getTipoDieta());
            sentencia.setString(4, pedido.getEstado());
            sentencia.setString(5, pedido.getNombreCliente());
            sentencia.setString(6,pedido.getRut());
            sentencia.setInt(7,pedido.getTelfono());
            if (pedido instanceof PedidoSalón){
                PedidoSalón pSAL = (PedidoSalón) pedido;
                sentencia.setInt(8,pSAL.getNumMesa());
                sentencia.setString(9,pSAL.getZonaLocal());
                sentencia.setString(10,"");
                sentencia.setInt(11,0);
                sentencia.setInt(12,0);
                sentencia.setString(12,"");
            } else if (pedido instanceof PedidoLlevar){
                PedidoLlevar pLLE = (PedidoLlevar) pedido;
                sentencia.setInt(8,0);
                sentencia.setString(9,"");
                sentencia.setString(10,pLLE.getTipoEmpaque());
                sentencia.setInt(11,pLLE.getMinRetiro());
                sentencia.setInt(12,0);
                sentencia.setString(13,"");
            }else {
                PedidoDomicilio pDOM = (PedidoDomicilio) pedido;
                sentencia.setInt(8,0);
                sentencia.setString(9,"");
                sentencia.setString(10,"");
                sentencia.setInt(11,0);
                sentencia.setInt(12,pDOM.getEnvioKm());
                sentencia.setString(13,pDOM.getTipoPrioridad());
            }
            sentencia.setString(14,pedido.getCodigo());
            sentencia.executeUpdate();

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
