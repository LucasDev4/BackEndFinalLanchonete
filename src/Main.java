import controller.PedidoController;
import model.Pedido;
import model.Produto;
import view.PedidoView;

public class Main {
    public static void main(String[] args) {
        PedidoView view = new PedidoView();
        PedidoController controller = new PedidoController(view);

        Produto hamburguer = new Produto(1, "X-Burger Artesanal", 22.00, 5); // 5 no estoque
        Produto batata = new Produto(2, "Batata Frita G", 15.00, 2);        // 2 no estoque
        Produto suco = new Produto(3, "Suco Natural de Laranja", 8.00, 10); // 10 no estoque

        System.out.println("=== SISTEMA DE PEDIDOS INICIADO ===\n");

        Pedido novoPedido = new Pedido(402);

        controller.incluirItemNoPedido(novoPedido, hamburguer, 2);
        controller.incluirItemNoPedido(novoPedido, suco, 1);

        controller.incluirItemNoPedido(novoPedido, batata, 3);

        controller.fecharPedido(novoPedido);
    }
}