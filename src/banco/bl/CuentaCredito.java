package banco.bl;

public class CuentaCredito extends Cuenta {
    private double limiteCredito;
    private String tipo;

    public CuentaCredito(String numeroCuenta, double limiteCredito, String tipo) {
        super(numeroCuenta, 0.0);
        this.limiteCredito = Math.max(limiteCredito, 500.0);
        this.tipo = tipo;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }


    @Override
    public boolean depositar(double monto) {
        // Las cuentas de crédito no admiten depósitos
        return false;
    }

    @Override
    public boolean retirar(double monto) {
        if (!isActiva() || monto <= 0) return false;
        if (getSaldo() - monto < -limiteCredito) return false;
        setSaldo(getSaldo() - monto);
        return true;
    }

    @Override
    public boolean pagar(double monto) {
        if (!isActiva() || monto <= 0) return false;
        if (getSaldo() + monto > 0) return false;
        setSaldo(getSaldo() + monto);
        return true;
    }

    @Override
    public String tipoCuenta() { return "Credito"; }

    public String getTipo() { return tipo; }
}
