package banco.bl;

public class CuentaAhorro extends Cuenta {
    private double porcentajeInteres;

    public CuentaAhorro(String numeroCuenta, double saldoInicial, double porcentajeInteres) {
        super(numeroCuenta, Math.max(saldoInicial, 100.0));
        this.porcentajeInteres = porcentajeInteres;

    }

    public double getPorcentajeInteres() {
        return porcentajeInteres;
    }


    @Override
    public boolean depositar(double monto) {
        if (!isActiva() || monto <= 0) return false;
        setSaldo(getSaldo() + monto);
        return true;
    }

    @Override
    public boolean retirar(double monto) {
        if (!isActiva() || monto <= 0) return false;
        if (getSaldo() - monto < 100) return false;
        setSaldo(getSaldo() - monto);
        return true;
    }

    @Override
    public boolean pagar(double monto) {
        return retirar(monto);
    }

    @Override
    public void generarInteres() {
        if (isActiva()) setSaldo(getSaldo() + getSaldo() * porcentajeInteres);
    }

    @Override
    public String tipoCuenta() { return "Ahorro"; }
}
