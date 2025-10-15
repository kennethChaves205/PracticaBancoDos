package banco.bl;

public abstract class Cuenta {
    private String numeroCuenta;
    private double saldo;
    private boolean activa;

    public Cuenta(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
        this.activa = true;
    }

    public String getNumeroCuenta() { return numeroCuenta; }
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }

    public abstract boolean depositar(double monto);
    public abstract boolean retirar(double monto);
    public abstract boolean pagar(double monto);

    public void generarInteres() {
        // Por defecto no hace nada
    }

    public abstract String tipoCuenta();

    @Override
    public String toString() {
        return tipoCuenta() + "{" +
                "numero='" + numeroCuenta + '\'' +
                ", saldo=" + saldo +
                ", activa=" + activa +
                '}';
    }
}

