import exceptions.OperacionInvalidaException;
import exceptions.SaldoInsuficienteException;

/**
 * Representa una cuenta corriente que cobra una comisión fija por retiros.
 * @author Andres Felipe Corredor Huertas
 */
public class CuentaCorriente extends CuentaBancaria {
    private static final double COMISION_RETIRO = 3000.0; // Comisión fija por retiros (COP)
    private static final double TASA_INTERES = 0.015; // 1.5% tasa de interés anual

    /**
     * Constructor para CuentaCorriente.
     * @param titular Titular de la cuenta
     * @param saldoInicial Saldo inicial en pesos colombianos
     * @param numeroCuenta Número de cuenta
     */
    public CuentaCorriente(String titular, double saldoInicial, String numeroCuenta) {
        super(titular, saldoInicial, numeroCuenta);
    }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteException, OperacionInvalidaException {
        double montoTotal = monto + COMISION_RETIRO;
        if (saldo < montoTotal) {
            throw new SaldoInsuficienteException(
                "Saldo insuficiente para realizar el retiro incluyendo comisión de " + COMISION_RETIRO,
                new OperacionInvalidaException("Fondos insuficientes para cubrir la comisión")
            );
        }
        super.retirar(montoTotal);
        RegistroTransacciones.registrarMovimiento(this.numeroCuenta, "Comisión por retiro", -COMISION_RETIRO, saldo);
    }

    @Override
    public double calcularIntereses() {
        double intereses = saldo * TASA_INTERES / 12; // Interés mensual
        return intereses;
    }
}