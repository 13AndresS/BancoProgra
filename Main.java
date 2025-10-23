import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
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
                        crearCuenta();
                        break;
                    case 2:
                        mostrarCuentas();
                        break;
                    case 3:
                        realizarDeposito();
                        break;
                    case 4:
                        realizarRetiro();
                        break;
                    case 5:
                        consultarSaldo();
                        break;
                    case 6:
                        calcularIntereses();
                        break;
                    case 7:
                        verHistorialTransacciones();
                        break;
                    case 8:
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
            System.out.println();
        }
           
    }

    private static void mostrarMenu() {
        System.out.println("\n=== SISTEMA BANCARIO ===");
        System.out.println("1. Crear nueva cuenta");
        System.out.println("2. Mostrar todas las cuentas");
        System.out.println("3. Realizar depósito");
        System.out.println("4. Realizar retiro");
        System.out.println("5. Consultar saldo");
        System.out.println("6. Calcular intereses");
        System.out.println("7. Ver historial de transacciones");
        System.out.println("8. Salir");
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
        System.out.println("Sistema bancario iniciado con éxito.");
        System.out.println("Use la opción 1 para crear nuevas cuentas.");
    }

    private static void verHistorialTransacciones() {
        System.out.println("\n=== HISTORIAL DE TRANSACCIONES ===");
        
        System.out.print("Ingrese el número de cuenta (o presione Enter para ver todas): ");
        String numeroCuenta = scanner.nextLine().trim();
        
        File archivo = new File("transacciones.csv");
        if (!archivo.exists()) {
            System.out.println("No hay transacciones registradas aún.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            boolean primeraLinea = true;
            boolean encontroTransacciones = false;

            while ((linea = reader.readLine()) != null) {
                if (primeraLinea) {
                    System.out.println("\n" + linea.replace(",", "\t\t"));
                    primeraLinea = false;
                    continue;
                }

                String[] campos = linea.split(",");
                if (numeroCuenta.isEmpty() || campos[1].equals(numeroCuenta)) {
                    encontroTransacciones = true;
                    System.out.printf("%s\t%s\t%s\t$%,12.2f\t$%,12.2f%n",
                        campos[0], campos[1], campos[2],
                        Double.parseDouble(campos[3]),
                        Double.parseDouble(campos[4]));
                }
            }

            if (!encontroTransacciones && !numeroCuenta.isEmpty()) {
                System.out.println("No se encontraron transacciones para la cuenta " + numeroCuenta);
            }

        } catch (IOException e) {
            System.out.println("Error al leer el historial de transacciones: " + e.getMessage());
        }
    }

    private static void crearCuenta() {
        System.out.println("\n=== CREAR NUEVA CUENTA ===");
        System.out.println("Tipos de cuenta disponibles:");
        System.out.println("1. Cuenta Corriente (Comisión por retiro: $3,000)");
        System.out.println("2. Cuenta de Ahorros (Interés anual: 3.5%)");
        System.out.println("3. Cuenta Empresarial (Límite retiro diario: $50,000,000)");
        System.out.print("\nSeleccione el tipo de cuenta: ");
        
        try {
            int tipoCuenta = Integer.parseInt(scanner.nextLine());
            if (tipoCuenta < 1 || tipoCuenta > 3) {
                System.out.println("Tipo de cuenta no válido.");
                return;
            }

            System.out.print("Ingrese el nombre del titular: ");
            String titular = scanner.nextLine();
            if (titular.trim().isEmpty()) {
                System.out.println("El nombre del titular no puede estar vacío.");
                return;
            }

            System.out.print("Ingrese el saldo inicial (COP): $");
            double saldoInicial = Double.parseDouble(scanner.nextLine());
            if (saldoInicial < 0) {
                System.out.println("El saldo inicial no puede ser negativo.");
                return;
            }

            // Generar número de cuenta único
            String numeroCuenta = generarNumeroCuenta(tipoCuenta);
            
            // Crear la cuenta según el tipo seleccionado
            CuentaBancaria nuevaCuenta = null;
            switch (tipoCuenta) {
                case 1:
                    nuevaCuenta = new CuentaCorriente(titular, saldoInicial, numeroCuenta);
                    break;
                case 2:
                    nuevaCuenta = new CuentaAhorros(titular, saldoInicial, numeroCuenta);
                    break;
                case 3:
                    nuevaCuenta = new CuentaEmpresarial(titular, saldoInicial, numeroCuenta);
                    break;
            }

            cuentas.put(numeroCuenta, nuevaCuenta);
            System.out.println("\n¡Cuenta creada exitosamente!");
            System.out.println("Número de cuenta: " + numeroCuenta);
            System.out.printf("Saldo inicial: $%,.2f%n", saldoInicial);

        } catch (NumberFormatException e) {
            System.out.println("Por favor ingrese un valor numérico válido.");
        }
    }

    private static String generarNumeroCuenta(int tipoCuenta) {
        String prefijo = switch (tipoCuenta) {
            case 1 -> "CC";
            case 2 -> "CA";
            case 3 -> "CE";
            default -> "XX";
        };
        
        // Encontrar el último número usado para este tipo de cuenta
        int maxNum = 0;
        for (String cuenta : cuentas.keySet()) {
            if (cuenta.startsWith(prefijo)) {
                try {
                    int num = Integer.parseInt(cuenta.substring(2));
                    maxNum = Math.max(maxNum, num);
                } catch (NumberFormatException e) {
                    // Ignorar si el formato no es el esperado
                }
            }
        }
        
        // Generar nuevo número incrementando en 1
        return String.format("%s%03d", prefijo, maxNum + 1);
    }
}