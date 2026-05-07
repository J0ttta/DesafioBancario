import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {

        System.out.println("""
                
                ************************************************
                """);

        System.out.println("DADOS INICIAIS DO CLIENTE");

        String nome = "João Maciel";
        String tipoDaConta = "Corrente";
        double saldo = 3000.0;
        int opcao = 0;

        System.out.println(String.format("""
                
                Nome:                         %s
                Tipo da conta:                %s
                Saldo:                        %.2f
                """, nome, tipoDaConta, saldo));

        System.out.println("***********************************************");

        String menu = """
                
                Operações 
                
                1- Consultar saldos 
                2- Receber valor
                3- Pix 
                4- Sair 
                
                ***********************************************
                """;

        Scanner leitura = new Scanner(System.in);

        while (opcao != 4) {

            System.out.println(menu);
            opcao = leitura.nextInt();

            if (opcao == 1) {

                System.out.println("O saldo atual é " + saldo);

            } else if (opcao == 2) {

                System.out.println("Valor recebido: ");
                double valor = leitura.nextDouble();

                saldo += valor;

                System.out.println("Novo saldo: " + saldo);

            } else if (opcao == 3) {

                System.out.println("Qual o valor da transferência?");
                double valor = leitura.nextDouble();

                if (valor > saldo) {
                    System.out.println("Saldo insuficiente");
                } else {
                    saldo -= valor;
                    System.out.println("Novo saldo: " + saldo);
                }

            } else if (opcao != 4) {

                System.out.println("Opção inválida");
            }
        }

        leitura.close();
    }
}