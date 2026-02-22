import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ContaCorrente conta1 = new ContaCorrente();
        conta1.nomeCliente = "Bilbo Bolseiro";
        conta1.cpfCliente = "111.222.333-00";
        conta1.agencia = "001";
        conta1.numeroConta = "1111";
        conta1.saldo = 500;

        ContaCorrente conta2 = new ContaCorrente();
        conta2.nomeCliente = "Gandalf, o Cinzento";
        conta2.cpfCliente = "222.111.444-00";
        conta2.agencia = "002";
        conta2.numeroConta = "2222";
        conta2.saldo = 10;

        int opcao = 0;

        while (opcao != -1) {

            System.out.println("\nEscolha a conta:");
            System.out.println("1 - Bilbo");
            System.out.println("2 - Gandalf");
            int escolhaConta = sc.nextInt();

            ContaCorrente contaAtual;

            if (escolhaConta == 1) {
                contaAtual = conta1;
            } else {
                contaAtual = conta2;
            }

            System.out.println("\n1 Depositar");
            System.out.println("2 Sacar");
            System.out.println("3 Transferir");
            System.out.println("-1 Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.print("Valor: ");
                double valor = sc.nextDouble();
                contaAtual.depositar(valor);

            } else if (opcao == 2) {
                System.out.print("Valor: ");
                double valor = sc.nextDouble();
                contaAtual.sacar(valor);

            } else if (opcao == 3) {
                System.out.print("Valor: ");
                double valor = sc.nextDouble();

                ContaCorrente destino;

                if (contaAtual == conta1) {
                    destino = conta2;
                } else {
                    destino = conta1;
                }

                contaAtual.transferir(valor, destino);
            }
        }

    }
}