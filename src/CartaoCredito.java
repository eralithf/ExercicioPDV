class CartaoCredito implements MeioPagamento {
    @Override
    public boolean processarPagamento(double valor) {
        System.out.println("Processando pagamento via Cartão de Crédito...");
        return true;
    }
}


