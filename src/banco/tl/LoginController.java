package banco.tl;

import banco.bl.Administrador;
import banco.bl.Cliente;

import java.sql.SQLException;

public class LoginController {

    private final ClienteController clienteController;
    private Administrador administrador;

    public LoginController(ClienteController clienteController) {
        this.clienteController = clienteController;
    }

    public void setAdministrador(Administrador administrador) {
        this.administrador = administrador;
    }

    public Administrador loginAdmin(String correo, String pass) {
        if (administrador != null && administrador.validarLogin(correo, pass)) {
            return administrador;
        }
        return null;
    }

    public Cliente loginCliente(String correo, String contrasenia) throws SQLException {
        return clienteController.loginCliente(correo, contrasenia);
    }
}
