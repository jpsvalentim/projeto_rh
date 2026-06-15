import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Funcionario> lista = new ArrayList<>();

        // Cadastro
        for (int i = 0; i < 2; i++) { // Ajuste para 10 no seu teste
            System.out.print("Tipo (1-Assalariado / 2-Horista): ");
            int tipo = sc.nextInt(); sc.nextLine();
            
            System.out.print("Nome: "); String nome = sc.nextLine();
            // (Adicione leitura de CPF, Endereço, etc aqui conforme necessário)

            if (tipo == 1) {
                System.out.print("Salário: ");
                lista.add(new Assalariado(nome, "000", "Rua A", "999", "RH", sc.nextDouble()));
            } else {
                System.out.print("Horas e Valor Hora: ");
                lista.add(new Horista(nome, "000", "Rua A", "999", "TI", sc.nextDouble(), sc.nextDouble()));
            }
        }

        // Mostrar
        System.out.println("\n--- Lista de Funcionários ---");
        for (Funcionario f : lista) f.mostrarDados();

        // Aumento
        System.out.print("\nInforme a % de aumento geral: ");
        double aumento = sc.nextDouble();
        for (Funcionario f : lista) f.aplicarAumento(aumento);

        System.out.println("\n--- Após Aumento ---");
        for (Funcionario f : lista) f.mostrarDados();
    }
}