# Actividad Calificable · Corte 1 — Clase encapsulada en Java

CONFIG:
FULL_NAME: ANDRES FELIPE NIÑO CASTILLO
GITHUB_USER: ninocastillo98

---

## Design decisions

Encapsulation was implemented by marking all fields as private and controlling access through specific getter and validation methods. The class invariant maintains that `saldo >= 0` at all times, which is guaranteed by throwing exceptions whenever invalid operations like negative deposits or overdrafts are attempted. Constructor chaining using `this(...)` ensures code reuse and guarantees that object initialization always goes through a single validated path. The equality contract was designed around the unique `numeroCuenta` property rather than transient values like the current balance. Therefore, `equals()` and `hashCode()` were overridden consistently based exclusively on `numeroCuenta` to uphold the general contract required by Java collections.

---

## Instrucciones de ejecución

### Requisitos
* Java JDK 8 o superior.

### Ejecución desde Terminal
1. Compilar los archivos Java:
   ```bash
   javac CuentaBancaria.java Main.java