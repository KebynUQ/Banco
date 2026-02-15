package uniquindio.edu.co.model;

public class CuentaAhorros extends CuentaBancaria {
    private static final double SALDO_MINIMO = 100_000;
    private static final double TASA_ANUAL = 0.036; // 3.6% anual

    public CuentaAhorros(String numeroCuenta, String titular, double saldoInicial, String fechaApertura) {
        super(numeroCuenta, titular, saldoInicial, fechaApertura);
        if (saldoInicial < SALDO_MINIMO) {
            throw new ReglaNegocioException("Cuenta de Ahorros requiere saldo inicial mínimo de " + SALDO_MINIMO);
        }
    }

    @Override
    public void retirar(double cantidad) {
        validarActiva();
        if (cantidad <= 0) throw new ReglaNegocioException("La cantidad a retirar debe ser mas que  0.");

        double saldoResultante = saldo - cantidad;

        // No sobregiro y debe mantener mínimo
        if (saldoResultante < SALDO_MINIMO) {
            throw new ReglaNegocioException("Retiro rechazado: debe mantenerse saldo mínimo de " + SALDO_MINIMO);
        }
        saldo = saldoResultante;
    }

    public void aplicarInteresMensual() {
        validarActiva();
        // interés mensual = tasa anual / 12
        double interes = saldo * (TASA_ANUAL / 12.0);
        saldo += interes;
    }

    @Override
    public double calcularComisionMensual() {
        return 0;
    }
}
