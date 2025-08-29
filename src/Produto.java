class Produto extends ProdutoBase {
    private String categoria;
    private String subcategoria;
    private String fabricante;

    public Produto(String nome, String descricao, double valorUnitario, int quantidadeEstoque,
                   String categoria, String subcategoria, String fabricante) {
        super(nome, descricao, valorUnitario, quantidadeEstoque);
        this.categoria = categoria;
        this.subcategoria = subcategoria;
        this.fabricante = fabricante;
    }

    @Override
    public boolean reduzirEstoque(int quantidade) {
        if (quantidade <= quantidadeEstoque) {
            quantidadeEstoque -= quantidade;
            return true;
        }
        return false;
    }
}
