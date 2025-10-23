import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Maneja el registro de transacciones en archivo CSV.
 * @author Andres Felipe Corredor Huertas
 */
public class RegistroTransacciones {
    private static final String ARCHIVO_CSV = "transacciones.csv";
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");


    /**
     * Registra una transacción en el archivo CSV.
     * @param numeroCuenta Número de cuenta
     * @param tipoMovimiento Tipo de transacción
     * @param monto Monto de la transacción en pesos
     * @param saldoFinal Saldo final después de la transacción en pesos
     */
    public static void registrarMovimiento(String numeroCuenta, String tipoMovimiento, double monto, double saldoFinal) {
        try {
            // Verificar si el archivo existe y crear encabezados si es necesario
            if (!new File(ARCHIVO_CSV).exists()) {
                try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_CSV))) {
                    writer.println("Fecha,Número de Cuenta,Tipo de Movimiento,Monto,Saldo Final");
                }
            }

            // Agregar el registro de la transacción
            try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_CSV, true))) {
                LocalDateTime fecha = LocalDateTime.now();
                String registro = String.format("%s,%s,%s,%.2f,%.2f",
                    fecha.format(FORMATO_FECHA),
                    numeroCuenta,
                    tipoMovimiento,
                    monto,
                    saldoFinal
                );
                writer.println(registro);
            }
        } catch (IOException e) {
            System.err.println("Error al registrar la transacción: " + e.getMessage());
            e.printStackTrace();
        }
    }
}