import Clases.Cuenta;
public class App {
    public static void main(String[] args) throws Exception {
        // Crear dos Cuentas
        Cuenta Cuenta1 = new Cuenta("Juan Pérez", "123456789", 1000.0, 0.05);
        Cuenta Cuenta2 = new Cuenta("María García", "987654321", 500.0, 0.03);

        System.out.println("Saldo inicial de " + Cuenta1.getNombre() + ": " + Cuenta1.getSaldo());
        System.out.println("Saldo inicial de " + Cuenta2.getNombre() + ": " + Cuenta2.getSaldo());

        // Simular una transferencia de Cuenta1 a Cuenta2
        double montoTransferencia = 200.0;
        Cuenta1.transferir(Cuenta2, montoTransferencia);

        System.out.println("\nDespués de la transferencia:");
        System.out.println("Saldo de " + Cuenta1.getNombre() + ": " + Cuenta1.getSaldo());
        System.out.println("Saldo de " + Cuenta2.getNombre() + ": " + Cuenta2.getSaldo());
    }
}