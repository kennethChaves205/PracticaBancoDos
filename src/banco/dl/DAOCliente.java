package banco.dl;

import banco.bl.Cliente;

import java.sql.*;
import java.util.ArrayList;

public class DAOCliente {

    public void insertar(Cliente c) throws SQLException {
        String sql = "INSERT INTO clientes " +
                "(cedula, nombre_completo, sexo, correo, profesion, direccion, contrasenia) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getCedula());
            ps.setString(2, c.getNombreCompleto());
            ps.setString(3, String.valueOf(c.getSexo()));
            ps.setString(4, c.getCorreoElectronico());
            ps.setString(5, c.getProfesion());
            ps.setString(6, c.getDireccion());
            ps.setString(7, c.getContrasenia());

            ps.executeUpdate();
        }
    }

    public Cliente buscarPorCedula(String cedula) throws SQLException {
        String sql = "SELECT * FROM clientes WHERE cedula = ?";
        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cedula);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return construirCliente(rs);
                }
            }
        }
        return null;
    }

    public Cliente buscarPorCorreoYContrasenia(String correo, String contrasenia) throws SQLException {
        String sql = "SELECT * FROM clientes WHERE correo = ? AND contrasenia = ?";
        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, correo);
            ps.setString(2, contrasenia);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return construirCliente(rs);
                }
            }
        }
        return null;
    }

    public ArrayList<Cliente> listarTodos() throws SQLException {
        ArrayList<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes ORDER BY nombre_completo";
        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(construirCliente(rs));
            }
        }
        return lista;
    }

    private Cliente construirCliente(ResultSet rs) throws SQLException {
        String nombre = rs.getString("nombre_completo");
        String cedula = rs.getString("cedula");
        char sexo = rs.getString("sexo").charAt(0);
        String correo = rs.getString("correo");
        String profesion = rs.getString("profesion");
        String direccion = rs.getString("direccion");
        String contrasenia = rs.getString("contrasenia");

        return new Cliente(nombre, cedula, sexo, correo, profesion, direccion, contrasenia);
    }
}
