class Dinheiro implements MeioPagamento {
    @Override
    public boolean processarPagamento(double valor) {
        System.out.println("Pagamento em dinheiro recebido.");
        return true;
    }
}
