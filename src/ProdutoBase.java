abstract class ProdutoBase {
    protected String nome;
    protected String descricao;
    protected double valorUnitario;
    protected int quantidadeEstoque;

    public ProdutoBase(String nome, String descricao, double valorUnitario, int quantidadeEstoque) {
        this.nome = nome;
        this.descricao = descricao;
        this.valorUnitario = valorUnitario;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public abstract boolean reduzirEstoque(int quantidade);

    public double getValorUnitario() {
        return valorUnitario;
    }
}