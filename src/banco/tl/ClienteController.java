package banco.tl;

import banco.bl.Cliente;
import banco.bl.Cuenta;
import banco.dl.DAOCliente;
import banco.dl.DAOCuenta;

import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteController {

    private final DAOCliente daoCliente;
    private final DAOCuenta daoCuenta;

    public ClienteController() {
        this.daoCliente = new DAOCliente();
        this.daoCuenta = new DAOCuenta();
    }

    public void registrarCliente(Cliente cliente) throws SQLException {
        daoCliente.insertar(cliente);
    }

    public Cliente buscarPorCedula(String cedula) throws SQLException {
        return daoCliente.buscarPorCedula(cedula);
    }

    public Cliente loginCliente(String correo, String contrasenia) throws SQLException {
        return daoCliente.buscarPorCorreoYContrasenia(correo, contrasenia);
    }

    public ArrayList<Cliente> listarClientes() throws SQLException {
        return daoCliente.listarTodos();
    }

    public ArrayList<Cuenta> listarCuentasCliente(String cedulaCliente) throws SQLException {
        return daoCuenta.listarPorCliente(cedulaCliente);
    }
}
