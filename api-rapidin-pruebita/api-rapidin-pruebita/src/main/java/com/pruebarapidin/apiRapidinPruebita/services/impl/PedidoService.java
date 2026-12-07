package com.pruebarapidin.apiRapidinPruebita.services.impl;

import com.pruebarapidin.apiRapidinPruebita.models.Pedido;
import com.pruebarapidin.apiRapidinPruebita.repositories.IPedidoRepository;
import com.pruebarapidin.apiRapidinPruebita.services.IPedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService implements IPedidoService {
    @Autowired
    IPedidoRepository repository;


    @Override
    public List<Pedido> obtenerPedidos() {
        return (List<Pedido>) repository.findAll();
    }

    @Override
    public Pedido crearPedido(Pedido p) {
        return repository.save(p);
    }

    @Override
    public Pedido modificarPorId(Pedido p, Integer id) {
        Pedido existe = repository.findById(id).orElse(null);

        if (existe != null ){
            existe.setDescripcion(p.getDescripcion());
            existe.setCosto(p.getCosto());
            return repository.save(existe);
        }
        return null;
    }

    @Override
    public Boolean eliminar(Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
