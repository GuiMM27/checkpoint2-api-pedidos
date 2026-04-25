package br.com.fiap3ESPH.checkpoint2.service;

import br.com.fiap3ESPH.checkpoint2.model.Pedido;
import br.com.fiap3ESPH.checkpoint2.repository.PedidoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    // Cria um novo pedido
    public Pedido createPedido(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    // Retorna todos os pedidos
    public List<Pedido> readAllPedidos() {
        return pedidoRepository.findAll();
    }

    // Busca um pedido pelo ID
    public Pedido readPedidoById(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pedido não encontrado."));
    }

    // Atualiza um pedido existente
    public Pedido updatePedido(Long id, Pedido pedido) {
        return pedidoRepository.findById(id)
                .map(existingPedido -> {
                    existingPedido.setClienteNome(pedido.getClienteNome());
                    existingPedido.setValorTotal(pedido.getValorTotal());
                    return pedidoRepository.save(existingPedido);
                })
                .orElseThrow(() -> new EntityNotFoundException("Pedido não encontrado."));
    }

    // Deleta um pedido pelo ID
    public void deletePedidoById(Long id) {
        try {
            pedidoRepository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new EntityNotFoundException("Pedido não encontrado.");
        }
    }
}