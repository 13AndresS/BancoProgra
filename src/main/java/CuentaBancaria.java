import exceptions.OperacionInvalidaException;
import exceptions.SaldoInsuficienteException;

/**
 * Clase base para todas las cuentas bancarias en el sistema.
 * @author Andres Felipe Corredor Huertas
 */
public abstract class CuentaBancaria {
    protected String titular;
    protected double saldo;
    protected String numeroCuenta;

    /**
     * Constructor para CuentaBancaria.
     * @param titular Titular de la cuenta
     * @param saldoInicial Saldo inicial en pesos
     * @param numeroCuenta Número de cuenta
     */
    public CuentaBancaria(String titular, double saldoInicial, String numeroCuenta) {
        this.titular = titular;
        this.saldo = saldoInicial;
        this.numeroCuenta = numeroCuenta;
    }

    /**
     * Deposita dinero en la cuenta.
     * @param monto Cantidad a depositar en pesos
     * @throws OperacionInvalidaException si el monto es negativo
     */
    public void depositar(double monto) throws OperacionInvalidaException {
        if (monto <= 0) {
            throw new OperacionInvalidaException("El monto a depositar debe ser positivo");
        }
        saldo += monto;
        RegistroTransacciones.registrarMovimiento(this.numeroCuenta, "Depósito", monto, saldo);
    }

    /**
     * Retira dinero de la cuenta.
     * @param monto Cantidad a retirar en pesos
     * @throws SaldoInsuficienteException si no hay fondos suficientes
     * @throws OperacionInvalidaException si el monto es negativo
     */
    public void retirar(double monto) throws SaldoInsuficienteException, OperacionInvalidaException {
        if (monto <= 0) {
            throw new OperacionInvalidaException("El monto a retirar debe ser positivo");
        }
        if (saldo < monto) {
            throw new SaldoInsuficienteException("Saldo insuficiente para realizar el retiro");
        }
        saldo -= monto;
        RegistroTransacciones.registrarMovimiento(this.numeroCuenta, "Retiro", -monto, saldo);
    }

    /**
     * Calcula los intereses de la cuenta.
     * @return Monto de intereses generados en pesos
     */
    public abstract double calcularIntereses();

    // Getters
    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }
}