package banco.dl;

import banco.bl.*;

import java.sql.*;
import java.util.ArrayList;

public class DAOCuenta {

    public void insertarCuentaAhorro(CuentaAhorro c, String cedulaCliente) throws SQLException {
        String sql = "INSERT INTO cuentas " +
                "(numero_cuenta, cedula_cliente, tipo, saldo, activa, porcentaje_interes) " +
                "VALUES (?, ?, 'AHORRO', ?, ?, ?)";
        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNumeroCuenta());
            ps.setString(2, cedulaCliente);
            ps.setDouble(3, c.getSaldo());
            ps.setBoolean(4, c.isActiva());
            ps.setDouble(5, c.getPorcentajeInteres());

            ps.executeUpdate();
        }
    }

    public void insertarCuentaDebito(CuentaDebito c, String cedulaCliente) throws SQLException {
        String sql = "INSERT INTO cuentas " +
                "(numero_cuenta, cedula_cliente, tipo, saldo, activa, porcentaje_interes) " +
                "VALUES (?, ?, 'DEBITO', ?, ?, ?)";
        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNumeroCuenta());
            ps.setString(2, cedulaCliente);
            ps.setDouble(3, c.getSaldo());
            ps.setBoolean(4, c.isActiva());
            ps.setDouble(5, c.getPorcentajeInteres());

            ps.executeUpdate();
        }
    }

    public void insertarCuentaCredito(CuentaCredito c, String cedulaCliente) throws SQLException {
        String sql = "INSERT INTO cuentas " +
                "(numero_cuenta, cedula_cliente, tipo, saldo, activa, limite_credito, tipo_credito) " +
                "VALUES (?, ?, 'CREDITO', ?, ?, ?, ?)";
        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNumeroCuenta());
            ps.setString(2, cedulaCliente);
            ps.setDouble(3, c.getSaldo());
            ps.setBoolean(4, c.isActiva());
            ps.setDouble(5, c.getLimiteCredito());
            ps.setString(6, c.getTipo());

            ps.executeUpdate();
        }
    }

    public Cuenta buscarPorNumero(String numeroCuenta) throws SQLException {
        String sql = "SELECT * FROM cuentas WHERE numero_cuenta = ?";
        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, numeroCuenta);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return construirCuenta(rs);
                }
            }
        }
        return null;
    }

    public ArrayList<Cuenta> listarPorCliente(String cedulaCliente) throws SQLException {
        ArrayList<Cuenta> lista = new ArrayList<>();
        String sql = "SELECT * FROM cuentas WHERE cedula_cliente = ?";
        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cedulaCliente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(construirCuenta(rs));
                }
            }
        }
        return lista;
    }

    public void actualizarSaldo(Cuenta c) throws SQLException {
        String sql = "UPDATE cuentas SET saldo = ?, activa = ? WHERE numero_cuenta = ?";
        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, c.getSaldo());
            ps.setBoolean(2, c.isActiva());
            ps.setString(3, c.getNumeroCuenta());

            ps.executeUpdate();
        }
    }

    private Cuenta construirCuenta(ResultSet rs) throws SQLException {
        String numero = rs.getString("numero_cuenta");
        double saldo = rs.getDouble("saldo");
        boolean activa = rs.getBoolean("activa");
        String tipo = rs.getString("tipo");

        Cuenta cuenta;
        switch (tipo) {
            case "AHORRO": {
                double porcentaje = rs.getDouble("porcentaje_interes");
                CuentaAhorro c = new CuentaAhorro(numero, saldo, porcentaje);
                c.setActiva(activa);
                cuenta = c;
                break;
            }
            case "DEBITO": {
                double porcentaje = rs.getDouble("porcentaje_interes");
                CuentaDebito c = new CuentaDebito(numero, saldo, porcentaje);
                c.setActiva(activa);
                cuenta = c;
                break;
            }
            case "CREDITO": {
                double limite = rs.getDouble("limite_credito");
                String tipoCredito = rs.getString("tipo_credito");
                CuentaCredito c = new CuentaCredito(numero, limite, tipoCredito);
                c.setActiva(activa);
                // saldo en crédito es el usado (negativo). Sobrescribimos.
                c.setSaldo(saldo);
                cuenta = c;
                break;
            }
            default:
                return null;
        }
        return cuenta;
    }
}
