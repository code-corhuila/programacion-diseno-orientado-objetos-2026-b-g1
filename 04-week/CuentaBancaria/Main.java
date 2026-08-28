public class Main {
    public static void main(String[] args) {
        System.out.println("--- PRUEBAS DE CREACIÓN Y VALIDACIÓN ---");
        CuentaBancaria cuenta1 = new CuentaBancaria("ACC-001", "Ana Pérez", 500.0);
        CuentaBancaria cuenta2 = new CuentaBancaria("ACC-002", "Carlos Gómez"); // Saldo inicial 0.0
        CuentaBancaria cuenta3 = new CuentaBancaria("ACC-001", "Ana P.", 1000.0); // Mismo número de cuenta que cuenta1

        System.out.println(cuenta1);
        System.out.println(cuenta2);

        // Pruebas de depositar y retirar válidos
        cuenta1.depositar(200.0);
        System.out.println("Saldo tras depósito de 200: " + cuenta1.getSaldo());

        cuenta1.retirar(100.0);
        System.out.println("Saldo tras retiro de 100: " + cuenta1.getSaldo());

        // Manejo de errores (Invariante y validaciones)
        try {
            cuenta1.depositar(-50.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error esperado en depósito: " + e.getMessage());
        }

        try {
            cuenta1.retirar(10000.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error esperado en retiro: " + e.getMessage());
        }

        System.out.println("\n--- PRUEBAS DE EQUALS Y HASHCODE ---");
        System.out.println("¿cuenta1 es igual a cuenta3? (mismo ID): " + cuenta1.equals(cuenta3)); // true
        System.out.println("¿cuenta1 es igual a cuenta2? (distinto ID): " + cuenta1.equals(cuenta2)); // false
    }
}