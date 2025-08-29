abstract class Pessoa {
    protected String nome;
    protected String telefone;
    protected Endereco endereco;
    protected String dataNascimento;

    public Pessoa(String nome, String telefone, Endereco endereco, String dataNascimento) {
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
        this.dataNascimento = dataNascimento;
    }

    public abstract String getIdentificacao();
}