class Supervisor extends Funcionario implements Aprovavel {
    private double limiteAprovacao;

    public Supervisor(String nome, String telefone, Endereco endereco, String dataNascimento, String matricula, double limiteAprovacao) {
        super(nome, telefone, endereco, dataNascimento, matricula);
        this.limiteAprovacao = limiteAprovacao;
    }

    @Override
    public boolean aprovarPedido(Pedido pedido) {
        return pedido.calcularValorTotal() <= limiteAprovacao;
    }
}
