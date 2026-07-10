import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n(1) criar uma loja");
            System.out.println("(2) criar um produto");
            System.out.println("(3) sair");
            System.out.print("Digite uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Nome da loja: ");
                String nome = scanner.nextLine();

                System.out.print("Quantidade de funcionários: ");
                int qtdFuncionarios = scanner.nextInt();

                System.out.print("Salário base: ");
                double salario = scanner.nextDouble();
                scanner.nextLine();

                System.out.print("Rua: ");
                String rua = scanner.nextLine();
                System.out.print("Cidade: ");
                String cidade = scanner.nextLine();
                System.out.print("Estado: ");
                String estado = scanner.nextLine();
                System.out.print("País: ");
                String pais = scanner.nextLine();
                System.out.print("CEP: ");
                String cep = scanner.nextLine();
                System.out.print("Número: ");
                String numero = scanner.nextLine();
                System.out.print("Complemento: ");
                String complemento = scanner.nextLine();
                Endereco endereco = new Endereco(rua, cidade, estado, pais, cep, numero, complemento);

                System.out.print("Dia de fundação: ");
                int dia = scanner.nextInt();
                System.out.print("Mês de fundação: ");
                int mes = scanner.nextInt();
                System.out.print("Ano de fundação: ");
                int ano = scanner.nextInt();
                scanner.nextLine();
                Data dataFundacao = new Data(dia, mes, ano);

                Loja loja = new Loja(nome, qtdFuncionarios, salario, endereco, dataFundacao);
                System.out.println(loja.toString());

            } else if (opcao == 2) {
                System.out.print("Nome do produto: ");
                String nome = scanner.nextLine();

                System.out.print("Preço: ");
                double preco = scanner.nextDouble();
                scanner.nextLine();

                System.out.print("Dia de validade: ");
                int dia = scanner.nextInt();
                System.out.print("Mês de validade: ");
                int mes = scanner.nextInt();
                System.out.print("Ano de validade: ");
                int ano = scanner.nextInt();
                scanner.nextLine();
                Data dataValidade = new Data(dia, mes, ano);

                Produto produto = new Produto(nome, preco, dataValidade);

                if (produto.estaVencido(new Data(20, 10, 2023))) {
                    System.out.println("PRODUTO VENCIDO");
                } else {
                    System.out.println("PRODUTO NÃO VENCIDO");
                }

            } else if (opcao != 3) {
                System.out.println("Opção inválida");
            }

        } while (opcao != 3);

        scanner.close();
    }
}