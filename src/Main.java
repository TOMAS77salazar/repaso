public class Main {
    public static void main(String[] args) {
        Cuenta_Banco cuenta = new Cuenta_Banco();

        cuenta.depositar(1000);
        cuenta.retirar(200);

        System.out.println("Saldo: " + cuenta.getSaldo()); // debe imprimir 300
    }
}
