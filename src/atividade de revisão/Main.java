import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(new Locale("pt", "BR")); // aceita salário com vírgula (3500,50)

        List<Funcionario> funcionarios = new ArrayList<>();

        System.out.print("Quantos funcionários deseja cadastrar? ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nFuncionário " + i + ":");
            System.out.print("Matrícula: ");
            int matricula = sc.nextInt();
            sc.nextLine(); // limpa o buffer
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Salário: ");
            double salario = sc.nextDouble();

            funcionarios.add(new Funcionario(matricula, nome, salario));
        }

        // 1. Exibir todos os funcionários
        System.out.println("\n=== Funcionários cadastrados ===");
        for (Funcionario f : funcionarios) {
            System.out.println(f);
        }

        // 2. Buscar por matrícula
        System.out.print("\nDigite a matrícula para buscar: ");
        int busca = sc.nextInt();
        Funcionario encontrado = null;
        for (Funcionario f : funcionarios) {
            if (f.getMatricula() == busca) {
                encontrado = f;
                break;
            }
        }
        if (encontrado != null) {
            System.out.println("Funcionário encontrado: " + encontrado);
        } else {
            System.out.println("Nenhum funcionário com a matrícula " + busca + ".");
        }

        // 3. Média salarial
        if (!funcionarios.isEmpty()) {
            double soma = 0;
            for (Funcionario f : funcionarios) {
                soma += f.getSalario();
            }
            System.out.println("\nMédia salarial: R$ "
                    + String.format("%.2f", soma / funcionarios.size()));

            // 4. Maior salário
            Funcionario maior = funcionarios.get(0);
            for (Funcionario f : funcionarios) {
                if (f.getSalario() > maior.getSalario()) {
                    maior = f;
                }
            }
            System.out.println("Maior salário: " + maior);
        } else {
            System.out.println("\nNenhum funcionário cadastrado.");
        }

        sc.close();
    }
}
