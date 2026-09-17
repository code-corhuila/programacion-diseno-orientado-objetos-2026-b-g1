# Actividad Práctica - Semana 5: Programación y Diseño Orientado a Objetos

## Descripción de la Clase
Se implementó la clase `CuentaBancaria` para integrar los conceptos fundamentales del Corte 1 (Encapsulamiento, Invariantes, Constructores en cadena, Identidad y Métodos lógicos).

## 1. Invariante Protegida
* **Invariante de Saldo:** El saldo de la cuenta bancaria nunca puede ser menor a cero (`saldo >= 0`). 
* **Mecanismo de protección:** No existen métodos `setSaldo()` genéricos. Las modificaciones de estado ocurren exclusivamente a través de métodos de dominio validados (`consignar` y `retirar`), los cuales lanzan excepciones (`IllegalArgumentException`) si se intenta vulnerar la regla.

## 2. Decisiones de Diseño
* **Identidad Inmutable:** El atributo `numeroCuenta` está declarado como `private final` y cuenta únicamente con su método `getter`, asegurando que la identidad de la cuenta no pueda ser alterada tras su creación.
* **Constructores en Cadena:** Se implementó un constructor completo con validaciones estrictas y un constructor reducido que inicializa el saldo en cero reutilizando el constructor principal mediante `this()`.
* **Igualdad por Identidad:** Los métodos `equals()` y `hashCode()` fueron sobrescritos utilizando exclusivamente el `numeroCuenta`, permitiendo un funcionamiento óptimo en estructuras de datos basadas en hash como `HashSet`.

## 3. Salida de las Pruebas (Console Output)
=== PRUEBAS DE LA CLASE CUENTA BANCARIA ===
[ÉXITO] Creada: CuentaBancaria [Número=C001, Titular=Juan Cabrera, Saldo=500.0]
Tras consignar 200: CuentaBancaria [Número=C001, Titular=Juan Cabrera, Saldo=700.0]
Tras retirar 100: CuentaBancaria [Número=C001, Titular=Juan Cabrera, Saldo=600.0]
[ÉXITO] Creada con constructor reducido: CuentaBancaria [Número=C002, Titular=Ana Gómez, Saldo=0.0]

--- Probando Casos Inválidos y Límites ---
[CAPTURADO CORRECTAMENTE] Saldo inicial negativo: El saldo inicial no puede ser negativo (Invariante violada).
[CAPTURADO CORRECTAMENTE] Retiro excesivo: Fondos insuficientes. Se viola la invariante del saldo mínimo.

--- Probando con HashSet ---
¿Se pudo agregar la cuenta duplicada con el mismo número?: false
Elementos en el HashSet (debe ser 1 por el equals/hashCode): 1