package banco.tl;

import banco.bl.*;
import banco.dl.DAOCuenta;

import java.sql.SQLException;

public class CuentaController {

    private final DAOCuenta daoCuenta;

    public CuentaController() {
        this.daoCuenta = new DAOCuenta();
    }

    public CuentaAhorro crearCuentaAhorro(Cliente cliente,
                                          String numero,
                                          double saldoInicial,
                                          double porcentaje) throws SQLException {
        CuentaAhorro c = new CuentaAhorro(numero, saldoInicial, porcentaje);
        daoCuenta.insertarCuentaAhorro(c, cliente.getCedula());
        cliente.agregarCuenta(c);
        return c;
    }

    public CuentaDebito crearCuentaDebito(Cliente cliente,
                                          String numero,
                                          double saldoInicial,
                                          double porcentaje) throws SQLException {
        CuentaDebito c = new CuentaDebito(numero, saldoInicial, porcentaje);
        daoCuenta.insertarCuentaDebito(c, cliente.getCedula());
        cliente.agregarCuenta(c);
        return c;
    }

    public CuentaCredito crearCuentaCredito(Cliente cliente,
                                            String numero,
                                            double limite,
                                            String tipo) throws SQLException {
        CuentaCredito c = new CuentaCredito(numero, limite, tipo);
        daoCuenta.insertarCuentaCredito(c, cliente.getCedula());
        cliente.agregarCuenta(c);
        return c;
    }

    public Cuenta buscarCuenta(String numeroCuenta) throws SQLException {
        return daoCuenta.buscarPorNumero(numeroCuenta);
    }

    public void actualizarSaldo(Cuenta cuenta) throws SQLException {
        daoCuenta.actualizarSaldo(cuenta);
    }
}
