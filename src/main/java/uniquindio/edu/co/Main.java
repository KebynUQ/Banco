package uniquindio.edu.co;

import uniquindio.edu.co.model.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        System.out.println("===== CASO 1: Cuenta Ahorros (María) =====");
        try {
            CuentaAhorros ahorrosMaria = new CuentaAhorros("1234567890", "María", 500_000, "2026-02-14");
            ahorrosMaria.mostrarInformacion();

            System.out.println("Intento de retiro: 450,000");
            ahorrosMaria.retirar(450_000); // debe fallar por saldo mínimo
            System.out.println("Saldo final: " + ahorrosMaria.getSaldo());
        } catch (ReglaNegocioException ex) {
            System.out.println("RECHAZADO: " + ex.getMessage());
        }

        System.out.println("\n===== CASO 2: Cuenta Corriente (Juan) =====");
        try {
            CuentaCorriente corrienteJuan = new CuentaCorriente("1111111111", "Juan", 50_000, "2026-02-14");
            corrienteJuan.mostrarInformacion();

            System.out.println("Retiro: 400,000");
            corrienteJuan.retirar(400_000); // queda -350,000
            System.out.println("Saldo final: " + corrienteJuan.getSaldo());
            System.out.println("¿Sobregiro?: " + (corrienteJuan.getSaldo() < 0));
        } catch (ReglaNegocioException ex) {
            System.out.println("RECHAZADO: " + ex.getMessage());
        }

        System.out.println("\n===== CASO 3: Cuenta Nómina (Pedro) =====");
        try {
            CuentaNomina nominaPedro = new CuentaNomina("2222222222", "Pedro", 100_000, "2026-02-14");

            // Mes 1 recibe salario
            System.out.println("Mes 1: recibe salario");
            nominaPedro.depositarSalario(1_000_000);
            CuentaBancaria c = nominaPedro.cerrarMes();
            System.out.println("Meses sin salario: " + ((CuentaNomina) c).getMesesSinSalario());

            // Mes 2 no recibe
            System.out.println("Mes 2: NO recibe salario");
            c = ((CuentaNomina) c).cerrarMes();
            System.out.println("Meses sin salario: " + ((CuentaNomina) c).getMesesSinSalario());

            // Mes 3 no recibe
            System.out.println("Mes 3: NO recibe salario");
            c = ((CuentaNomina) c).cerrarMes();
            System.out.println("Meses sin salario: " + ((CuentaNomina) c).getMesesSinSalario());

            // Mes 4 no recibe -> se convierte
            System.out.println("Mes 4: NO recibe salario (debe convertir)");
            c = ((CuentaNomina) c).cerrarMes();

            System.out.println("Tipo de cuenta resultante: " + c.getClass().getSimpleName());
            c.mostrarInformacion();

        } catch (ReglaNegocioException ex) {
            System.out.println("RECHAZADO: " + ex.getMessage());
        }
    }
}
