package controller;

import model.Pedido;
import model.Produto;
import view.PedidoView;

public class PedidoController {
    private PedidoView view;

    public PedidoController(PedidoView view) {
        this.view = view;
    }

    public void incluirItemNoPedido(Pedido pedido, Produto produto, int quantidade) {
        if (produto.temEstoqueDisponivel(quantidade)) {
            produto.baixarEstoque(quantidade);
            pedido.adicionarItem(produto, quantidade);
            view.exibirConfirmacaoItem(produto.getNome(), quantidade);
        } else {
            view.exibirErroEstoque(produto.getNome());
        }
    }

    public void fecharPedido(Pedido pedido) {
        pedido.setStatus("Finalizado");
        view.exibirRelatorioVenda(pedido);
    }
}