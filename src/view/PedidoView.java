package view;

import model.Pedido;
import model.Produto;

public class PedidoView {

    public void exibirConfirmacaoItem(String nomeProduto, int quantidade) {
        System.out.println("[SUCESSO] " + quantidade + "x " + nomeProduto + " adicionado(s) ao pedido.");
    }

    public void exibirErroEstoque(String nomeProduto) {
        System.out.println("[ERRO ESTOQUE] Não há unidades suficientes de '" + nomeProduto + "' para atender o pedido.");
    }

    public void exibirRelatorioVenda(Pedido pedido) {
        System.out.println("\n|=====================================|");
        System.out.println("|       RELATÓRIO DE VENDA / RECIBO   |");
        System.out.println("|=====================================|");
        System.out.println("|Pedido ID: " + pedido.getId() + "                       |");
        System.out.println("|Status   : " + pedido.getStatus() + "                |");
        System.out.println("|-------------------------------------|");
        System.out.println("Itens Solicitados:");

        for (Produto p : pedido.getItens()) {
            System.out.println(" * " + p.getNome() + " - R$ " + p.getPreco());
        }

        System.out.println("|-------------------------------------|");
        System.out.println("|       TOTAL COBRADO: R$ " + pedido.getTotal()+"        |");
        System.out.println("|=====================================|\n");
    }
}