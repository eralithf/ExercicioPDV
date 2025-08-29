class Pix implements MeioPagamento {
    @Override
    public boolean processarPagamento(double valor) {
        System.out.println("Processando pagamento via Pix...");
        return true;
    }
}
