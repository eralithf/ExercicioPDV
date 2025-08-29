class Cheque implements MeioPagamento {
    @Override
    public boolean processarPagamento(double valor) {
        System.out.println("Pagamento em cheque registrado.");
        return true;
    }
}
