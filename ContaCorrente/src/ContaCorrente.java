public class ContaCorrente {

    String nomeCliente;
    String cpfCliente;
    String agencia;
    String numeroConta;
    double saldo;

    // Depositar
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito realizado. Saldo: " + saldo);
        } else {
            System.out.println("Valor inválido.");
        }
    }

    // Sacar
    public void sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            System.out.println("Saque realizado. Saldo: " + saldo);
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    // Transferir
    public void transferir(double valor, ContaCorrente destino) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            destino.saldo += valor;
            System.out.println("Transferência realizada.");
        } else {
            System.out.println("Transferência não permitida.");
        }
    }

}