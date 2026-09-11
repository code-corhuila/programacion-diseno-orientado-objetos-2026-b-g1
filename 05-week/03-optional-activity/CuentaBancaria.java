import java.util.Objects;

public class CuentaBancaria {
    // 2. Atributo de solo lectura (identidad)
    private final String numeroCuenta;
    
    // 1. Encapsulamiento y estado sujeto a invariante (saldo >= 0)
    private double saldo;
    private String titular;

    // 3. Constructor completo con validación
    public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial) {
        if (numeroCuenta == null || numeroCuenta.isBlank()) {
            throw new IllegalArgumentException("El número de cuenta no puede estar vacío.");
        }
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("El titular no puede estar vacío.");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo (Invariante violada).");
        }
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // 3. Constructor reducido que delega con this()
    public CuentaBancaria(String numeroCuenta, String titular) {
        this(numeroCuenta, titular, 0.0); // Saldo por defecto en 0
    }

    // Getter para la identidad (solo lectura, sin setter)
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    // 4. Operaciones de dominio validadas (sin setters genéricos)
    public void consignar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a consignar debe ser mayor a cero.");
        }
        this.saldo += monto;
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a retirar debe ser mayor a cero.");
        }
        if (this.saldo - monto < 0) {
            throw new IllegalArgumentException("Fondos insuficientes. Se viola la invariante del saldo mínimo.");
        }
        this.saldo -= monto;
    }

    // 5. toString legible
    @Override
    public String toString() {
        return "CuentaBancaria [Número=" + numeroCuenta + ", Titular=" + titular + ", Saldo=" + saldo + "]";
    }

    // 5. equals basado en la identidad (numeroCuenta)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CuentaBancaria that = (CuentaBancaria) o;
        return numeroCuenta.equals(that.numeroCuenta);
    }

    // 5. hashCode basado en la identidad
    @Override
    public int hashCode() {
        return Objects.hash(numeroCuenta);
    }
}