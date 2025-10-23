import exceptions.OperacionInvalidaException;
import exceptions.SaldoInsuficienteException;

/**
 * Representa una cuenta de ahorros que genera intereses mensuales.
 * @author Andres Felipe Corredor Huertas
 */
public class CuentaAhorros extends CuentaBancaria {
    private static final double TASA_INTERES = 0.035; // 3.5% tasa de interés anual

    /**
     * Constructor para CuentaAhorros.
     * @param titular Titular de la cuenta
     * @param saldoInicial Saldo inicial en pesos colombianos
     * @param numeroCuenta Número de cuenta
     */
    public CuentaAhorros(String titular, double saldoInicial, String numeroCuenta) {
        super(titular, saldoInicial, numeroCuenta);
    }

    @Override
    public double calcularIntereses() {
        double intereses = saldo * TASA_INTERES / 12; // Interés mensual
        try {
            depositar(intereses); // Agregar intereses automáticamente al saldo
            RegistroTransacciones.registrarMovimiento(this.numeroCuenta, "Intereses mensuales", intereses, saldo);
        } catch (OperacionInvalidaException e) {
            // Esto nunca debería ocurrir ya que los intereses siempre son positivos
            e.printStackTrace();
        }
        return intereses;
    }
}