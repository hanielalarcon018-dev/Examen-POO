package duoc.cl.examen_restaurante.dao;

import duoc.cl.examen_restaurante.model.Pedido;

import java.util.List;

public interface PedidoBD {

    List<Pedido> obtenerTodo() throws PersistenciaException;
    void eliminar(String codigo) throws PersistenciaException;
    void insertar(Pedido pedido) throws PersistenciaException;
    void actualizar(Pedido pedido) throws PersistenciaException;
}
