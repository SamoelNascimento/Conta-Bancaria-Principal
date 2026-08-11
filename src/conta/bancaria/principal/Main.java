package conta.bancaria;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("João Silva", "123.456.789-10", 500.0);

        conta.consultarSaldo();
        conta.sacar(100);
        conta.consultarSaldo();
        conta.depositar(1000);
        conta.consultarSaldo();
        conta.sacar(22000);
        conta.sacar(-22000);
        conta.depositar(-1000);
    }
}
