package com.pruebarapidin.apiRapidinPruebita.repositories;


import com.pruebarapidin.apiRapidinPruebita.models.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPedidoRepository extends JpaRepository<Pedido, Integer> {
}