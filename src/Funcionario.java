abstract class Funcionario extends Pessoa {
    protected String matricula;

    public Funcionario(String nome, String telefone, Endereco endereco, String dataNascimento, String matricula) {
        super(nome, telefone, endereco, dataNascimento);
        this.matricula = matricula;
    }

    @Override
    public String getIdentificacao() {
        return matricula;
    }
}
