import java.util.*;

public class Main {
    public static void main(String[] args) {


        Endereco endCliente = new Endereco("Rua das Flores", "São Paulo", "SP", "01234-567");
        Endereco endEmpresa = new Endereco("Av. Paulista", "São Paulo", "SP", "04567-890");


        Empresa empresa = new Empresa("12.345.678/0001-99", "Loja Exemplo", "Exemplo LTDA", endEmpresa);


        Cliente cliente = new Cliente("João Silva", "1199999-8888", endCliente, "01/01/1990", "123.456.789-00");


        Vendedor vendedor = new Vendedor("Maria Vendedora", "1191111-2222", endEmpresa, "15/05/1985", "VEND001");


        Supervisor supervisor = new Supervisor("Carlos Supervisor", "1193333-4444", endEmpresa, "20/03/1980", "SUP001", 1000.0);


        Produto p1 = new Produto("Notebook", "Notebook Dell i5", 3000.0, 10, "Informática", "Computadores", "Dell");
        Produto p2 = new Produto("Mouse", "Mouse Logitech", 100.0, 50, "Informática", "Acessórios", "Logitech");


        Pedido pedido = new Pedido(cliente, vendedor);
        pedido.adicionarItem(p1, 1); // 1 notebook
        pedido.adicionarItem(p2, 2); // 2 mouses


        System.out.println("Cliente: " + cliente.getIdentificacao() + " - " + cliente.nome);
        System.out.println("Vendedor: " + vendedor.getIdentificacao() + " - " + vendedor.nome);
        System.out.println("Valor total do pedido: R$ " + pedido.calcularValorTotal());


        if (!supervisor.aprovarPedido(pedido)) {
            System.out.println("Pedido precisa de aprovação e NÃO FOI aprovado.");
        } else {
            System.out.println("Pedido aprovado pelo supervisor.");
        }


        MeioPagamento pagamento = new Pix(); // você pode trocar por CartaoCredito, Dinheiro, Cheque
        pedido.setPagamento(pagamento);


        if (pedido.finalizar()) {
            System.out.println("Pedido finalizado com sucesso!");
        } else {
            System.out.println("Falha ao processar pagamento.");
        }
    }
}
