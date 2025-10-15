package banco.bl;

import java.util.ArrayList;

public class Administrador {
    private String nombreCompleto;
    private String cedula;
    private String correoElectronico;
    private String contrasenia;

    private ArrayList<Cliente> clientes;

    public Administrador(String nombreCompleto, String cedula, String correoElectronico, String contrasenia) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.correoElectronico = correoElectronico;
        this.contrasenia = contrasenia;
        this.clientes = new ArrayList<>();
    }

    public String getNombreCompleto() { return nombreCompleto; }

    public void registrarCliente(Cliente c) { clientes.add(c); }

    public ArrayList<Cliente> getClientes() { return clientes; }

    public boolean validarLogin(String correo, String pass) {
        return correoElectronico.equals(correo) && contrasenia.equals(pass);
    }

    public void listarClientesYCuentas() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        System.out.println("\n=== Listado de Clientes y Cuentas ===");
        for (Cliente c : clientes) {
            System.out.println("Cliente: " + c.getNombreCompleto() + " | Cédula: " + c.getCedula());
            if (c.getCuentas().isEmpty()) {
                System.out.println("  No tiene cuentas registradas.");
            } else {
                for (Cuenta cuenta : c.getCuentas()) {
                    System.out.println("  " + cuenta);
                }
            }
        }
    }
}
