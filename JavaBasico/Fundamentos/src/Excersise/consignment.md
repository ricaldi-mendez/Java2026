🏦 Ejercicio Propuesto: Mini Sistema de Gestión Bancaria
📌 Contexto

Un banco necesita un sistema para gestionar cuentas de clientes, permitir operaciones básicas y generar reportes simples.

🧩 Requerimientos del Sistema
1️⃣ Clase Cliente

Representa a un cliente del banco.

🔹 Atributos

id (int)

nombre (String)

dni (String)

email (String)

🔹 Funcionalidad

Constructor con validaciones básicas (nombre no vacío, DNI válido).

Getters y setters.

2️⃣ Clase CuentaBancaria

Representa una cuenta asociada a un cliente.

🔹 Atributos

numeroCuenta (String)

cliente (Cliente)

saldo (double)

activa (boolean)

🔹 Métodos

depositar(double monto)

Valida que el monto sea mayor a 0.

retirar(double monto)

No permite retirar si:

la cuenta está inactiva

el monto es mayor al saldo

transferir(CuentaBancaria destino, double monto)

Usa retirar y depositar

No permite transferencias a la misma cuenta

activarCuenta() / desactivarCuenta()

mostrarEstadoCuenta()

3️⃣ Clase Banco

Gestiona todas las cuentas del sistema.

🔹 Atributos

nombre (String)

List<CuentaBancaria> cuentas

🔹 Métodos

crearCuenta(Cliente cliente, String numeroCuenta)

buscarCuenta(String numeroCuenta)

mostrarCuentasActivas()

mostrarReporteGeneral()

Total de cuentas

Total de saldo en el banco

Cuentas activas vs inactivas

4️⃣ Clase Main

Debe simular el uso real del sistema:

Crear clientes

Crear cuentas bancarias

Realizar:

depósitos

retiros

transferencias

Activar y desactivar cuentas

Mostrar reportes

▶️ Reglas de Negocio Importantes (Lógica)

✔ No se permiten montos negativos
✔ No se puede retirar más dinero del disponible
✔ No se puede transferir a la misma cuenta
✔ Solo cuentas activas pueden operar
✔ Todas las operaciones deben mostrar mensajes claros

🖥️ Salida Esperada (Ejemplo)
Cuenta 001 creada correctamente
Cuenta 002 creada correctamente

Depósito exitoso: +1500.00
Saldo actual: 1500.00

Retiro exitoso: -500.00
Saldo actual: 1000.00

Transferencia realizada a cuenta 002
Monto transferido: 300.00

Cuenta 002 desactivada
Error: la cuenta está inactiva

--- REPORTE GENERAL ---
Banco: Banco Central
Total de cuentas: 2
Cuentas activas: 1
Cuentas inactivas: 1
Saldo total en el banco: 1700.00

🧠 Conceptos Avanzados que Practicas

Relaciones entre clases (composición)

Validaciones reales

Lógica de negocio

Uso de List

Reutilización de métodos

Simulación de procesos reales

Código escalable (muy usado en empresas