package uniquindio.edu.co.model;

public class CuentaCorriente extends CuentaBancaria {
    private static final double LIMITE_SOBREGIRO = 500_000; // puede llegar a -500.000
    private static final double COMISION_FIJA = 15_000;
    private static final double INTERES_SOBREGIRO_MENSUAL = 0.02; // 2%

    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial, String fechaApertura) {
        super(numeroCuenta, titular, saldoInicial, fechaApertura);
    }

    @Override
    public void retirar(double cantidad) {
        validarActiva();
        if (cantidad <= 0) throw new ReglaNegocioException("La cantidad a retirar debe ser > 0.");

        double saldoResultante = saldo - cantidad;
        if (saldoResultante < -LIMITE_SOBREGIRO) {
            throw new ReglaNegocioException("Retiro rechazado: excede límite de sobregiro de " + LIMITE_SOBREGIRO);
        }
        saldo = saldoResultante;
    }

    @Override
    public double calcularComisionMensual() {
        double comision = COMISION_FIJA;

        // 2% de interés mensual sobre monto en sobregiro (si saldo negativo)
        if (saldo < 0) {
            double montoSobregiro = Math.abs(saldo);
            comision += montoSobregiro * INTERES_SOBREGIRO_MENSUAL;
        }
        return comision;
    }

    public void aplicarCorteMensual() {
        validarActiva();
        double comision = calcularComisionMensual();
        // comisión también respeta límite de sobregiro
        double saldoResultante = saldo - comision;
        if (saldoResultante < -LIMITE_SOBREGIRO) {
            throw new ReglaNegocioException("Corte mensual dejaría la cuenta por debajo del límite de sobregiro.");
        }
        saldo = saldoResultante;
    }
}