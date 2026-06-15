public class Horista extends Funcionario {
    private double horasTrabalhadas, valorHora;

    public Horista(String nome, String cpf, String end, String tel, String setor, double horas, double valor) {
        super(nome, cpf, end, tel, setor);
        this.horasTrabalhadas = horas;
        this.valorHora = valor;
    }

    @Override
    public double calcularPagamento() { return horasTrabalhadas * valorHora; }

    @Override
    public void aplicarAumento(double pct) { this.valorHora += (this.valorHora * pct / 100); }
}