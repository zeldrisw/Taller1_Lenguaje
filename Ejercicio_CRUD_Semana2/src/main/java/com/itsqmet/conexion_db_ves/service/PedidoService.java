package com.itsqmet.conexion_db_ves.service;

import com.itsqmet.conexion_db_ves.model.Pedido;
import com.itsqmet.conexion_db_ves.model.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    public List<Pedido> obtenerTodo() {
        return pedidoRepository.findAll();
    }

    public Optional<Pedido> buscarPorId(Long id) {
        return pedidoRepository.findById(id);
    }

    public Pedido crear(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    public Optional<Pedido> actualizar(Long id, Pedido pedido) {
        return pedidoRepository.findById(id)
                .map(pedidoExistente -> {

                    pedidoExistente.setFecha(pedido.getFecha());
                    pedidoExistente.setTotal(pedido.getTotal());

                    return pedidoRepository.save(pedidoExistente);
                });
    }

    public boolean eliminar(Long id) {
        if (pedidoRepository.existsById(id)) {
            pedidoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}