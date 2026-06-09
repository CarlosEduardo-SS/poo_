package encapsulamento_e_herança;

import java.util.ArrayList;
import java.util.Scanner;

public class Main4 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        ArrayList<Funcionario> funcionarios = new ArrayList<>();

        int opcao = 0;

        while (opcao != 4) {

            System.out.println("\n--- MENU ---");
            System.out.println("1 - Cadastrar Gerente");
            System.out.println("2 - Cadastrar Vendedor");
            System.out.println("3 - Listar Funcionários");
            System.out.println("4 - Sair");
            System.out.print("Digite a opção: ");

            opcao = leitor.nextInt();
            leitor.nextLine();

            switch (opcao) {

                case 1:

                    Gerente gerente = new Gerente();

                    System.out.print("Nome do gerente: ");
                    gerente.setNome(leitor.nextLine());

                    System.out.print("Salário: ");
                    gerente.setSalario(leitor.nextDouble());
                    leitor.nextLine();

                    funcionarios.add(gerente);

                    System.out.println("Gerente cadastrado!");
                    break;

                case 2:

                    Vendedor vendedor = new Vendedor();

                    System.out.print("Nome do vendedor: ");
                    vendedor.setNome(leitor.nextLine());

                    System.out.print("Salário: ");
                    vendedor.setSalario(leitor.nextDouble());

                    System.out.print("Quantidade de vendas: ");
                    vendedor.setQuantidadeVendas(leitor.nextInt());
                    leitor.nextLine();

                    funcionarios.add(vendedor);

                    System.out.println("Vendedor cadastrado!");
                    break;

                case 3:

                    System.out.println("\n--- LISTA DE FUNCIONÁRIOS ---");

                    for (Funcionario f : funcionarios) {
                        System.out.println(
                                "Nome: " + f.getNome()
                                + " | Salário Final: R$ "
                                + f.calcularSalarioFinal());
                    }

                    break;

                case 4:
                    System.out.println("Programa encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        leitor.close();
    }
}