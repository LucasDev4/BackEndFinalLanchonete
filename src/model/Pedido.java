package model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int id;
    private List<Produto> itens;
    private double total;
    private String status;

    public Pedido(int id) {
        this.id = id;
        this.itens = new ArrayList<>();
        this.total = 0.0;
        this.status = "Pendente";
    }

    public int getId() { return id; }
    public List<Produto> getItens() { return itens; }
    public double getTotal() { return total; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void adicionarItem(Produto produto, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            this.itens.add(produto);
        }
        this.total += produto.getPreco() * quantidade;
    }
}