class Cliente extends Pessoa {
    private String cpf;

    public Cliente(String nome, String telefone, Endereco endereco, String dataNascimento, String cpf) {
        super(nome, telefone, endereco, dataNascimento);
        this.cpf = cpf;
    }

    @Override
    public String getIdentificacao() {
        return cpf;
    }
}
