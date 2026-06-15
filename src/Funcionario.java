public abstract class Funcionario {
    private String nome, cpf, endereco, telefone, setor;

    public Funcionario(String nome, String cpf, String endereco, String telefone, String setor) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.telefone = telefone;
        this.setor = setor;
    }

    public abstract double calcularPagamento();
    public abstract void aplicarAumento(double porcentagem);

    public void mostrarDados() {
        System.out.println("Nome: " + nome + " | Setor: " + setor + " | Pagamento: R$ " + calcularPagamento());
    }
}