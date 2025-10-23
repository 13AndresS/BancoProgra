import exceptions.OperacionInvalidaException;
import exceptions.SaldoInsuficienteException;

/**
 * Representa una cuenta empresarial con límites de retiro.
 * @author Andres Felipe Corredor Huertas
 */
public class CuentaEmpresarial extends CuentaBancaria {
    private static final double LIMITE_RETIRO_DIARIO = 50000000.0; // 50 millones de pesos
    private static final double TASA_INTERES = 0.025; // 2.5% tasa de interés anual
    private double retirosDiarios = 0.0;

    /**
     * Constructor para CuentaEmpresarial.
     * @param titular Titular de la cuenta
     * @param saldoInicial Saldo inicial en pesos colombianos
     * @param numeroCuenta Número de cuenta
     */
    public CuentaEmpresarial(String titular, double saldoInicial, String numeroCuenta) {
        super(titular, saldoInicial, numeroCuenta);
    }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteException, OperacionInvalidaException {
        if (retirosDiarios + monto > LIMITE_RETIRO_DIARIO) {
            throw new OperacionInvalidaException(
                "Se ha excedido el límite diario de retiro",
                new SaldoInsuficienteException("Límite diario alcanzado: " + LIMITE_RETIRO_DIARIO)
            );
        }
        super.retirar(monto);
        retirosDiarios += monto;
    }

    /**
     * Reinicia el contador de retiros diarios.
     * Debe ser llamado al inicio de cada día.
     */
    public void resetearRetirosDiarios() {
        retirosDiarios = 0.0;
    }

    @Override
    public double calcularIntereses() {
        return saldo * TASA_INTERES / 12; // Interés mensual
    }
}