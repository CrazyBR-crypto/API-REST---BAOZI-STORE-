package br.com.baozi.store.service;

import br.com.baozi.store.model.Pedido;
import br.com.baozi.store.model.Produto;
import br.com.baozi.store.repository.ClienteRepository;
import br.com.baozi.store.repository.PedidoRepository;
import br.com.baozi.store.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteRepository clienteRepository,
                         ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    public Pedido criar(Pedido pedido) {
        validarReferencias(pedido);
        return pedidoRepository.save(pedido);
    }

    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    public Pedido buscar(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Pedido não encontrado: " + id));
    }

    public Pedido atualizar(Long id, Pedido dados) {
        Pedido existente = buscar(id);
        validarReferencias(dados);
        existente.setClienteId(dados.getClienteId());
        existente.setProdutoId(dados.getProdutoId());
        existente.setQuantidade(dados.getQuantidade());
        return pedidoRepository.save(existente);
    }

    public void excluir(Long id) {
        Pedido existente = buscar(id);
        pedidoRepository.delete(existente);
    }

    private void validarReferencias(Pedido pedido) {
        if (pedido.getClienteId() == null || !clienteRepository.existsById(pedido.getClienteId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "O cliente informado não existe.");
        }
        Produto produto = produtoRepository.findById(pedido.getProdutoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "O produto informado não existe."));
        if (Boolean.FALSE.equals(produto.getEstoque())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "O produto está indisponível em estoque.");
        }
        if (pedido.getQuantidade() == null || pedido.getQuantidade() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "A quantidade deve ser maior que zero.");
        }
    }
}
