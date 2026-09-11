import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== PRUEBAS DE LA CLASE CUENTA BANCARIA ===");

        try {
            CuentaBancaria cuenta1 = new CuentaBancaria("C001", "Juan Cabrera", 500.0);
            System.out.println("[ÉXITO] Creada: " + cuenta1);
            
            cuenta1.consignar(200.0);
            System.out.println("Tras consignar 200: " + cuenta1);
            
            cuenta1.retirar(100.0);
            System.out.println("Tras retirar 100: " + cuenta1);
        } catch (Exception e) {
            System.out.println("[ERROR INESPERADO]: " + e.getMessage());
        }

        try {
            CuentaBancaria cuenta2 = new CuentaBancaria("C002", "Ana Gómez");
            System.out.println("[ÉXITO] Creada con constructor reducido: " + cuenta2);
        } catch (Exception e) {
            System.out.println("[ERROR INESPERADO]: " + e.getMessage());
        }

        System.out.println("\n--- Probando Casos Inválidos y Límites ---");
        
        try {
            new CuentaBancaria("C003", "Carlos", -50.0);
        } catch (IllegalArgumentException e) {
            System.out.println("[CAPTURADO] Saldo inicial negativo: " + e.getMessage());
        }

        try {
            CuentaBancaria cuenta3 = new CuentaBancaria("C003", "Carlos", 100.0);
            cuenta3.retirar(150.0);
        } catch (IllegalArgumentException e) {
            System.out.println("[CAPTURADO] Retiro excesivo: " + e.getMessage());
        }

        System.out.println("\n--- Probando con HashSet ---");
        Set<CuentaBancaria> bancoSet = new HashSet<>();
        
        CuentaBancaria cA = new CuentaBancaria("C999", "Test 1", 1000.0);
        CuentaBancaria cB = new CuentaBancaria("C999", "Test Copia", 5000.0);

        bancoSet.add(cA);
        boolean agregadoDuplicado = bancoSet.add(cB);

        System.out.println("¿Se pudo agregar la cuenta duplicada?: " + agregadoDuplicado);
        System.out.println("Elementos en el HashSet: " + bancoSet.size());
    }
}