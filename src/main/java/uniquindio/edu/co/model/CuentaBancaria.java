package uniquindio.edu.co.model;

public abstract class CuentaBancaria {
    private final String numeroCuenta,fechaApertura;
    private String titular;
    protected double saldo;
    protected EstadoCuenta estado;

    protected CuentaBancaria(String numeroCuenta, String titular, double saldoInicial, String fechaApertura) {
        validarNumeroCuenta(numeroCuenta);
        if (titular == null || titular.isBlank()) {
            throw new ReglaNegocioException("Titular inválido.");
        }
        if (fechaApertura == null || fechaApertura.isBlank()) {
            throw new ReglaNegocioException("Fecha de apertura inválida.");
        }
        if (saldoInicial < 0) {
            throw new ReglaNegocioException("Saldo inicial no puede ser negativo.");
        }

        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.fechaApertura = fechaApertura;
        this.estado = EstadoCuenta.ACTIVA;
    }

    private void validarNumeroCuenta(String numeroCuenta) {
        if (numeroCuenta == null || !numeroCuenta.matches("\\d{10}")) {
            throw new ReglaNegocioException("El número de cuenta debe ser un String de exactamente 10 dígitos.");
        }
    }


    public final void depositar(double cantidad) {
        validarActiva();
        if (cantidad <= 0) throw new ReglaNegocioException("La cantidad a depositar debe ser mayor aa 0.");
        saldo += cantidad;
    }

    public abstract void retirar(double cantidad);

    public abstract double calcularComisionMensual();

    public final double getSaldo() {
        return saldo;
    }

    public final void bloquear() {
        if (estado == EstadoCuenta.CERRADA) throw new ReglaNegocioException("No se puede bloquear una cuenta cerraga.");
        estado = EstadoCuenta.BLOQUEADA;
    }

    public final void desbloquear() {
        if (estado == EstadoCuenta.CERRADA) throw new ReglaNegocioException("No se puede desbloquear una cuenta cerrada.");
        estado = EstadoCuenta.ACTIVA;
    }

    public final void cerrar() {
        estado = EstadoCuenta.CERRADA;
    }

    protected final void validarActiva() {
        if (estado == EstadoCuenta.BLOQUEADA) throw new ReglaNegocioException("Cuenta BLOQUEADA: operación no permitida.");
        if (estado == EstadoCuenta.CERRADA) throw new ReglaNegocioException("Cuenta CERRADA: operación no permitida.");
    }

    public void mostrarInformacion() {
        System.out.println("=== " + getClass().getSimpleName() + " ===");
        System.out.println("Cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Fecha apertura: " + fechaApertura);
        System.out.println("Estado: " + estado);
        System.out.println("Saldo: " + saldo);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{numeroCuenta='" + numeroCuenta + "', titular='" + titular + "', saldo=" + saldo
                + ", fechaApertura='" + fechaApertura + "', estado=" + estado + "}";
    }
}
