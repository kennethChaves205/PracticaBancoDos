package banco.bl;

import java.util.ArrayList;

public class Cliente {
    private String nombreCompleto;
    private String cedula;
    private char sexo;
    private String correoElectronico;
    private String profesion;
    private String direccion;
    private String contrasenia;
    public char getSexo() { return sexo; }
    public String getCorreoElectronico() { return correoElectronico; }
    public String getProfesion() { return profesion; }
    public String getDireccion() { return direccion; }
    public String getContrasenia() { return contrasenia; }



    private ArrayList<Cuenta> cuentas;

    public Cliente(String nombreCompleto, String cedula, char sexo, String correoElectronico, String profesion, String direccion, String contrasenia) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.sexo = sexo;
        this.correoElectronico = correoElectronico;
        this.profesion = profesion;
        this.direccion = direccion;
        this.contrasenia = contrasenia;
        this.cuentas = new ArrayList<>();
    }

    public String getNombreCompleto() { return nombreCompleto; }
    public String getCedula() { return cedula; }
    public ArrayList<Cuenta> getCuentas() { return cuentas; }

    public void agregarCuenta(Cuenta c) { cuentas.add(c); }

    public boolean validarLogin(String correo, String pass) {
        return correoElectronico.equals(correo) && contrasenia.equals(pass);
    }

    public double saldoConsolidado() {
        double total = 0;
        for (Cuenta c : cuentas) total += c.getSaldo();
        return total;


    }
}
