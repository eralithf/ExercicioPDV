import java.util.ArrayList;
import java.util.List;

class Pedido {
    private Cliente cliente;
    private Vendedor vendedor;
    private List<ItemPedido> itens = new ArrayList<>();
    private MeioPagamento pagamento;

    public Pedido(Cliente cliente, Vendedor vendedor) {
        this.cliente = cliente;
        this.vendedor = vendedor;
    }

    public void adicionarItem(Produto produto, int quantidade) {
        if (produto.reduzirEstoque(quantidade)) {
            itens.add(new ItemPedido(produto, quantidade));
        }
    }

    public double calcularValorTotal() {
        return itens.stream().mapToDouble(ItemPedido::calcularSubtotal).sum();
    }

    public void setPagamento(MeioPagamento pagamento) {
        this.pagamento = pagamento;
    }

    public boolean finalizar() {
        return pagamento.processarPagamento(calcularValorTotal());
    }
}
