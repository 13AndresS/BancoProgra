import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Clase principal para demostrar la funcionalidad del sistema bancario.
 * @author Andres Felipe Corredor Huertas
 */
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Map<String, CuentaBancaria> cuentas = new HashMap<>();
    
    public static void main(String[] args) {
        inicializarCuentas();
        
        while (true) {
            try {
                mostrarMenu();
                int opcion = Integer.parseInt(scanner.nextLine());
                
                switch (opcion) {
                    case 1:
                        mostrarCuentas();
                        break;
                    case 2:
                        realizarDeposito();
                        break;
                    case 3:
                        realizarRetiro();
                        break;
                    case 4:
                        consultarSaldo();
                        break;
                    case 5:
                        calcularIntereses();
                        break;
                    case 6:
                        System.out.println("¡Gracias por usar el sistema bancario!");
                        return;
                    default:
                        System.out.println("Opción no válida. Por favor intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un número válido.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                if (e.getCause() != null) {
                    System.out.println("Causa: " + e.getCause().getMessage());
                }
            }
        }
           
    }

    private static void mostrarMenu() {
        System.out.println("\n=== SISTEMA BANCARIO ===");
        System.out.println("1. Mostrar todas las cuentas");
        System.out.println("2. Realizar depósito");
        System.out.println("3. Realizar retiro");
        System.out.println("4. Consultar saldo");
        System.out.println("5. Calcular intereses");
        System.out.println("6. Salir");
        System.out.print("\nSeleccione una opción: ");
    }

    private static void mostrarCuentas() {
        System.out.println("\n=== CUENTAS DISPONIBLES ===");
        for (CuentaBancaria cuenta : cuentas.values()) {
            System.out.printf("Cuenta %s - Titular: %s - Saldo: $%,.2f%n",
                cuenta.getNumeroCuenta(),
                cuenta.getTitular(),
                cuenta.getSaldo());
        }
    }

    private static void realizarDeposito() {
        System.out.print("\nIngrese el número de cuenta: ");
        String numeroCuenta = scanner.nextLine();
        
        CuentaBancaria cuenta = cuentas.get(numeroCuenta);
        if (cuenta == null) {
            System.out.println("La cuenta no existe.");
            return;
        }

        System.out.print("Ingrese el monto a depositar: $");
        try {
            double monto = Double.parseDouble(scanner.nextLine());
            cuenta.depositar(monto);
            System.out.printf("Depósito exitoso. Nuevo saldo: $%,.2f%n", cuenta.getSaldo());
        } catch (NumberFormatException e) {
            System.out.println("Por favor ingrese un monto válido.");
        } catch (OperacionInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void realizarRetiro() {
        System.out.print("\nIngrese el número de cuenta: ");
        String numeroCuenta = scanner.nextLine();
        
        CuentaBancaria cuenta = cuentas.get(numeroCuenta);
        if (cuenta == null) {
            System.out.println("La cuenta no existe.");
            return;
        }

        System.out.print("Ingrese el monto a retirar: $");
        try {
            double monto = Double.parseDouble(scanner.nextLine());
            cuenta.retirar(monto);
            System.out.printf("Retiro exitoso. Nuevo saldo: $%,.2f%n", cuenta.getSaldo());
        } catch (NumberFormatException e) {
            System.out.println("Por favor ingrese un monto válido.");
        } catch (OperacionInvalidaException | SaldoInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());
            if (e.getCause() != null) {
                System.out.println("Causa: " + e.getCause().getMessage());
            }
        }
    }

    private static void consultarSaldo() {
        System.out.print("\nIngrese el número de cuenta: ");
        String numeroCuenta = scanner.nextLine();
        
        CuentaBancaria cuenta = cuentas.get(numeroCuenta);
        if (cuenta == null) {
            System.out.println("La cuenta no existe.");
            return;
        }

        System.out.printf("Titular: %s%n", cuenta.getTitular());
        System.out.printf("Saldo actual: $%,.2f%n", cuenta.getSaldo());
    }

    private static void calcularIntereses() {
        System.out.print("\nIngrese el número de cuenta: ");
        String numeroCuenta = scanner.nextLine();
        
        CuentaBancaria cuenta = cuentas.get(numeroCuenta);
        if (cuenta == null) {
            System.out.println("La cuenta no existe.");
            return;
        }

        double intereses = cuenta.calcularIntereses();
        System.out.printf("Intereses generados: $%,.2f%n", intereses);
        System.out.printf("Saldo actual: $%,.2f%n", cuenta.getSaldo());
    }

    private static void inicializarCuentas() {
        cuentas.put("CC001", new CuentaCorriente("Juan Pérez", 1000000.0, "CC001"));
        cuentas.put("CA001", new CuentaAhorros("María López", 2000000.0, "CA001"));
        cuentas.put("CE001", new CuentaEmpresarial("Empresa XYZ", 10000000.0, "CE001"));

            // Demostrar operaciones
            System.out.println("=== Demostración del Sistema Bancario (COP) ===\n");

            // Operaciones de Cuenta Corriente
            System.out.println("Cuenta Corriente:");
    }
}