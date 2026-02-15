package uniquindio.edu.co.model;

public class CuentaNomina extends CuentaBancaria {
    private static final double COMISION_SIN_SALARIO = 8_000;

    private int mesesSinSalario = 0;
    private boolean recibioSalarioEnMes = false;

    public CuentaNomina(String numeroCuenta, String titular, double saldoInicial, String fechaApertura) {
        super(numeroCuenta, titular, saldoInicial, fechaApertura);
    }

    public void depositarSalario(double cantidad) {
        // depósito de salario sin comisión
        depositar(cantidad);
        recibioSalarioEnMes = true;
    }

    @Override
    public void retirar(double cantidad) {
        //no sobre gir
        validarActiva();
        if (cantidad <= 0) throw new ReglaNegocioException("La cantidad a retirar debe ser > 0.");
        if (saldo - cantidad < 0) {
            throw new ReglaNegocioException("Retiro rechazado: Cuenta Nómina no permite sobregiro.");
        }
        saldo -= cantidad;
    }

    @Override
    public double calcularComisionMensual() {
        // Si no recibe salario en el mes, cobra 8.000
        return recibioSalarioEnMes ? 0 : COMISION_SIN_SALARIO;
    }

    /**
     * Simula cierre de mes:
     * - Si recibió salario: mesesSinSalario = 0 y sin comisión
     * - Si no: cobra comisión y suma 1 mes sin salario
     * - Si llega a 3 meses sin salario consecutivos: se convierte a CuentaCorriente
     */
    public CuentaBancaria cerrarMes() {
        validarActiva();

        if (recibioSalarioEnMes) {
            mesesSinSalario = 0;
        } else {
            mesesSinSalario++;
            // cobra comisión (sin permitir saldo negativo)
            if (saldo - COMISION_SIN_SALARIO < 0) {
                throw new ReglaNegocioException("No hay saldo suficiente para comisión de nómina sin salario.");
            }
            saldo -= COMISION_SIN_SALARIO;
        }

        // Reset del indicador mensual
        recibioSalarioEnMes = false;

        if (mesesSinSalario >= 3) {
            // Conversión a corriente (mismo saldo)
            return new CuentaCorriente("9999999999", "CONVERTIDA-" + System.currentTimeMillis(), saldo, "CONVERSION");
            // Nota: Para un sistema real, se conservaría el mismo número o se haría proceso formal.
        }
        return this;
    }

    public int getMesesSinSalario() {
        return mesesSinSalario;
    }
}