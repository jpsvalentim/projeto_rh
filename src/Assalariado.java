public public class Assalariado extends Funcionario {
    private double salario;

    public Assalariado(String nome, String cpf, String end, String tel, String setor, double salario) {
        super(nome, cpf, end, tel, setor);
        this.salario = salario;
    }

    @Override
    public double calcularPagamento() { return salario; }

    @Override
    public void aplicarAumento(double pct) { this.salario += (this.salario * pct / 100); }
} {
    
}
