package com.pruebarapidin.apiRapidinPruebita.services;

import com.pruebarapidin.apiRapidinPruebita.models.Pedido;

import java.util.List;

public interface IPedidoService {
    public List<Pedido> obtenerPedidos();

    public Pedido crearPedido(Pedido p);

    public Pedido modificarPorId(Pedido p, Integer id);

    public Boolean eliminar(Integer id);
}
