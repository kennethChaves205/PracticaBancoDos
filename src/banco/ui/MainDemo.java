package banco.ui;

import banco.bl.*;
import banco.tl.ClienteController;
import banco.tl.CuentaController;
import banco.tl.LoginController;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class MainDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ClienteController clienteController = new ClienteController();
        CuentaController cuentaController = new CuentaController();
        LoginController loginController = new LoginController(clienteController);

        // Crear administrador al inicio
        System.out.println("=== Configuración inicial de Administrador ===");
        System.out.print("Nombre completo: ");
        String nombreAdmin = sc.nextLine();
        System.out.print("Cédula: ");
        String cedulaAdmin = sc.nextLine();
        System.out.print("Correo: ");
        String correoAdmin = sc.nextLine();
        System.out.print("Contraseña: ");
        String passAdmin = sc.nextLine();

        Administrador admin = new Administrador(nombreAdmin, cedulaAdmin, correoAdmin, passAdmin);
        loginController.setAdministrador(admin);

        int opcionPrincipal = -1;
        while (opcionPrincipal != 0) {
            System.out.println("\n=== Menú Principal ===");
            System.out.println("1. Login Administrador");
            System.out.println("2. Login Cliente");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcionPrincipal = leerEntero(sc);

            switch (opcionPrincipal) {
                case 1 -> menuAdministrador(sc, admin, clienteController, cuentaController);
                case 2 -> menuLoginCliente(sc, clienteController, cuentaController);
                case 0 -> System.out.println("Saliendo de la aplicación...");
                default -> System.out.println("Opción inválida.");
            }
        }

        sc.close();
    }

    private static void menuAdministrador(Scanner sc,
                                          Administrador admin,
                                          ClienteController clienteController,
                                          CuentaController cuentaController) {

        System.out.println("\n=== Login Administrador ===");
        System.out.print("Correo: ");
        String correo = sc.nextLine();
        System.out.print("Contraseña: ");
        String pass = sc.nextLine();

        if (!admin.validarLogin(correo, pass)) {
            System.out.println("Credenciales inválidas.");
            return;
        }

        int op = -1;
        while (op != 0) {
            System.out.println("\n=== Menú Administrador ===");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Listar clientes (desde BD)");
            System.out.println("3. Crear cuenta para cliente");
            System.out.println("4. Listar clientes y cuentas (en memoria)");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            op = leerEntero(sc);

            try {
                switch (op) {
                    case 1 -> registrarCliente(sc, admin, clienteController);
                    case 2 -> listarClientesBD(clienteController);
                    case 3 -> crearCuentaParaCliente(sc, admin, cuentaController, clienteController);
                    case 4 -> admin.listarClientesYCuentas();
                    case 0 -> System.out.println("Volviendo al menú principal...");
                    default -> System.out.println("Opción inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Error de BD: " + e.getMessage());
            }
        }
    }

    private static void menuLoginCliente(Scanner sc,
                                         ClienteController clienteController,
                                         CuentaController cuentaController) {
        System.out.println("\n=== Login Cliente ===");
        System.out.print("Correo: ");
        String correo = sc.nextLine();
        System.out.print("Contraseña: ");
        String pass = sc.nextLine();

        try {
            Cliente cliente = clienteController.loginCliente(correo, pass);
            if (cliente == null) {
                System.out.println("Credenciales inválidas.");
                return;
            }

            int op = -1;
            while (op != 0) {
                System.out.println("\n=== Menú Cliente ===");
                System.out.println("1. Ver cuentas");
                System.out.println("2. Depositar en cuenta");
                System.out.println("3. Retirar de cuenta");
                System.out.println("4. Ver saldo consolidado");
                System.out.println("0. Volver");
                System.out.print("Opción: ");
                op = leerEntero(sc);

                switch (op) {
                    case 1 -> verCuentasDeCliente(clienteController, cliente);
                    case 2 -> operarCuenta(sc, clienteController, cuentaController, cliente, true);
                    case 3 -> operarCuenta(sc, clienteController, cuentaController, cliente, false);
                    case 4 -> {
                        double saldo = cliente.saldoConsolidado();
                        System.out.println("Saldo total en todas sus cuentas: " + saldo);
                    }
                    case 0 -> System.out.println("Volviendo al menú principal...");
                    default -> System.out.println("Opción inválida.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error de BD: " + e.getMessage());
        }
    }

    // ====== Funciones de apoyo del menú ======

    private static void registrarCliente(Scanner sc,
                                         Administrador admin,
                                         ClienteController clienteController) throws SQLException {

        System.out.println("\n=== Registrar Cliente ===");
        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine();
        System.out.print("Cédula: ");
        String cedula = sc.nextLine();
        System.out.print("Sexo (M/F): ");
        char sexo = sc.nextLine().toUpperCase().charAt(0);
        System.out.print("Correo: ");
        String correo = sc.nextLine();
        System.out.print("Profesión: ");
        String profesion = sc.nextLine();
        System.out.print("Dirección: ");
        String direccion = sc.nextLine();
        System.out.print("Contraseña: ");
        String contrasenia = sc.nextLine();

        Cliente nuevo = new Cliente(nombre, cedula, sexo, correo, profesion, direccion, contrasenia);

        // Persistir en BD
        clienteController.registrarCliente(nuevo);
        // Guardar en memoria del administrador
        admin.registrarCliente(nuevo);

        System.out.println("✔ Cliente registrado correctamente.");
    }

    private static void listarClientesBD(ClienteController clienteController) throws SQLException {
        System.out.println("\n=== Clientes en la BD ===");
        ArrayList<Cliente> clientes = clienteController.listarClientes();
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        for (Cliente c : clientes) {
            System.out.println(c);
        }
    }

    private static void crearCuentaParaCliente(Scanner sc,
                                               Administrador admin,
                                               CuentaController cuentaController,
                                               ClienteController clienteController) throws SQLException {

        System.out.println("\n=== Crear Cuenta para Cliente ===");
        System.out.print("Cédula del cliente: ");
        String cedula = sc.nextLine();

        Cliente cliente = null;
        for (Cliente c : admin.getClientes()) {
            if (c.getCedula().equals(cedula)) {
                cliente = c;
                break;
            }
        }

        if (cliente == null) {
            // Intentar traerlo desde BD
            cliente = clienteController.buscarPorCedula(cedula);
            if (cliente == null) {
                System.out.println("No se encontró el cliente.");
                return;
            }
            // Lo agregamos al administrador para tenerlo en memoria
            admin.registrarCliente(cliente);
        }

        System.out.println("1. Cuenta Ahorro");
        System.out.println("2. Cuenta Débito");
        System.out.println("3. Cuenta Crédito");
        System.out.print("Tipo de cuenta: ");
        int tipo = leerEntero(sc);

        System.out.print("Número de cuenta: ");
        String numero = sc.nextLine();

        switch (tipo) {
            case 1 -> {
                System.out.print("Saldo inicial: ");
                double saldo = leerDouble(sc);
                System.out.print("Porcentaje de interés: ");
                double porcentaje = leerDouble(sc);
                cuentaController.crearCuentaAhorro(cliente, numero, saldo, porcentaje);
                System.out.println("✔ Cuenta de ahorro creada.");
            }
            case 2 -> {
                System.out.print("Saldo inicial: ");
                double saldo = leerDouble(sc);
                System.out.print("Porcentaje de interés: ");
                double porcentaje = leerDouble(sc);
                cuentaController.crearCuentaDebito(cliente, numero, saldo, porcentaje);
                System.out.println("✔ Cuenta de débito creada.");
            }
            case 3 -> {
                System.out.print("Límite de crédito: ");
                double limite = leerDouble(sc);
                System.out.print("Tipo de crédito (Clásica, Oro, etc.): ");
                String tipoCred = sc.nextLine();
                cuentaController.crearCuentaCredito(cliente, numero, limite, tipoCred);
                System.out.println("✔ Cuenta de crédito creada.");
            }
            default -> System.out.println("Tipo inválido.");
        }
    }

    private static void verCuentasDeCliente(ClienteController clienteController,
                                            Cliente cliente) throws SQLException {
        System.out.println("\n=== Cuentas del cliente ===");
        ArrayList<Cuenta> cuentasBD = clienteController.listarCuentasCliente(cliente.getCedula());
        if (cuentasBD.isEmpty()) {
            System.out.println("No tiene cuentas registradas.");
            return;
        }
        for (Cuenta c : cuentasBD) {
            System.out.println(c);
        }
    }

    private static void operarCuenta(Scanner sc,
                                     ClienteController clienteController,
                                     CuentaController cuentaController,
                                     Cliente cliente,
                                     boolean esDeposito) throws SQLException {

        System.out.print("Número de cuenta: ");
        String numero = sc.nextLine();

        Cuenta cuenta = cuentaController.buscarCuenta(numero);
        if (cuenta == null) {
            System.out.println("No se encontró la cuenta.");
            return;
        }

        System.out.print("Monto: ");
        double monto = leerDouble(sc);

        boolean ok;
        if (esDeposito) {
            cuenta.depositar(monto);
            ok = true;
        } else {
            ok = cuenta.retirar(monto);
        }

        if (!ok) {
            System.out.println("Operación no válida. Revise el saldo / límite.");
            return;
        }

        // Actualizar en BD
        cuentaController.actualizarSaldo(cuenta);

        // Actualizar en el objeto cliente en memoria
        for (Cuenta c : cliente.getCuentas()) {
            if (c.getNumeroCuenta().equals(cuenta.getNumeroCuenta())) {
                c.setSaldo(cuenta.getSaldo());
                break;
            }
        }

        System.out.println("✔ Operación realizada correctamente.");
    }

    // ====== lecturas seguras ======

    private static int leerEntero(Scanner sc) {
        while (true) {
            try {
                String linea = sc.nextLine();
                return Integer.parseInt(linea.trim());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un número entero válido: ");
            }
        }
    }

    private static double leerDouble(Scanner sc) {
        while (true) {
            try {
                String linea = sc.nextLine();
                return Double.parseDouble(linea.trim());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un número válido: ");
            }
        }
    }
}
