package banco.ui;

import banco.bl.*;
import java.util.Scanner;

public class MainDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Administrador admin = null;

        while (admin == null) {
            System.out.println("=== Crear Administrador ===");
            System.out.print("Nombre completo: ");
            String nombre = sc.nextLine();
            System.out.print("Cédula: ");
            String cedula = sc.nextLine();
            System.out.print("Correo: ");
            String correo = sc.nextLine();
            System.out.print("Contraseña: ");
            String pass = sc.nextLine();

            admin = new Administrador(nombre, cedula, correo, pass);
            System.out.println("Administrador creado exitosamente.\n");
        }

        boolean salirApp = false;
        while (!salirApp) {
            System.out.println("\n=== Login ===");
            System.out.print("Correo: ");
            String loginCorreo = sc.nextLine();
            System.out.print("Contraseña: ");
            String loginPass = sc.nextLine();

            if (admin.validarLogin(loginCorreo, loginPass)) {
                System.out.println("Bienvenido Administrador: " + admin.getNombreCompleto());
                boolean salirAdmin = false;
                while (!salirAdmin) {
                    System.out.println("\n--- Menú Administrador ---");
                    System.out.println("1. Registrar Cliente");
                    System.out.println("2. Registrar Cuenta para Cliente");
                    System.out.println("3. Listar Clientes y Cuentas");
                    System.out.println("4. Salir");
                    System.out.print("Opción: ");
                    int opcion = sc.nextInt(); sc.nextLine();

                    switch(opcion) {
                        case 1:
                            System.out.print("Nombre: "); String n = sc.nextLine();
                            System.out.print("Cédula: "); String ce = sc.nextLine();
                            System.out.print("Sexo (M/F): "); char s = sc.nextLine().charAt(0);
                            System.out.print("Correo: "); String co = sc.nextLine();
                            System.out.print("Profesión: "); String p = sc.nextLine();
                            System.out.print("Dirección: "); String d = sc.nextLine();
                            System.out.print("Contraseña: "); String passCli = sc.nextLine();
                            Cliente c = new Cliente(n, ce, s, co, p, d, passCli);
                            admin.registrarCliente(c);
                            System.out.println("Cliente registrado exitosamente.");
                            break;

                        case 2:
                            System.out.print("Cédula del cliente: ");
                            String cedCliente = sc.nextLine();
                            Cliente cliente = null;
                            for (Cliente cl : admin.getClientes()) {
                                if (cl.getCedula().equals(cedCliente)) { cliente = cl; break; }
                            }
                            if (cliente == null) {
                                System.out.println("Cliente no encontrado.");
                                break;
                            }

                            System.out.println("Tipo de cuenta a crear: 1-Ahorro, 2-Débito, 3-Crédito");
                            int tipoC = sc.nextInt(); sc.nextLine();
                            System.out.print("Número de cuenta: "); String numC = sc.nextLine();

                            switch(tipoC) {
                                case 1:
                                    System.out.print("Saldo inicial: "); double salA = sc.nextDouble();
                                    System.out.print("Porcentaje de interés: "); double piA = sc.nextDouble(); sc.nextLine();
                                    cliente.agregarCuenta(new CuentaAhorro(numC, salA, piA));
                                    System.out.println("Cuenta de ahorro creada.");
                                    break;
                                case 2:
                                    System.out.print("Saldo inicial: "); double salD = sc.nextDouble();
                                    System.out.print("Porcentaje de interés: "); double piD = sc.nextDouble(); sc.nextLine();
                                    cliente.agregarCuenta(new CuentaDebito(numC, salD, piD));
                                    System.out.println("Cuenta de débito creada.");
                                    break;
                                case 3:
                                    System.out.print("Límite de crédito: "); double limC = sc.nextDouble(); sc.nextLine();
                                    System.out.print("Tipo: "); String tipoCr = sc.nextLine();
                                    cliente.agregarCuenta(new CuentaCredito(numC, limC, tipoCr));
                                    System.out.println("Cuenta de crédito creada.");
                                    break;
                                default: System.out.println("Opción inválida."); break;
                            }
                            break;

                        case 3:
                            admin.listarClientesYCuentas();
                            break;

                        case 4:
                            salirAdmin = true;
                            break;

                        default:
                            System.out.println("Opción inválida.");
                    }
                }

            } else {
                boolean clienteValido = false;
                for (Cliente cl : admin.getClientes()) {
                    if (cl.validarLogin(loginCorreo, loginPass)) {
                        clienteValido = true;
                        System.out.println("Bienvenido Cliente: " + cl.getNombreCompleto());

                        boolean salirCli = false;
                        while (!salirCli) {
                            System.out.println("\n--- Menú Cliente ---");
                            System.out.println("1. Depositar");
                            System.out.println("2. Retirar");
                            System.out.println("3. Pagar/Abonar crédito");
                            System.out.println("4. Generar intereses");
                            System.out.println("5. Ver saldo consolidado");
                            System.out.println("6. Ver cuentas");
                            System.out.println("7. Salir");
                            System.out.print("Opción: "); int opc = sc.nextInt(); sc.nextLine();

                            switch(opc) {
                                case 1:
                                    System.out.print("Número de cuenta: "); String nDep = sc.nextLine();
                                    System.out.print("Monto: "); double mDep = sc.nextDouble(); sc.nextLine();
                                    boolean depExito = false;
                                    for (Cuenta cu : cl.getCuentas()) {
                                        if ((cu.tipoCuenta().equals("Ahorro") || cu.tipoCuenta().equals("Débito")) && cu.getNumeroCuenta().equals(nDep)) {
                                            depExito = cu.depositar(mDep);
                                            break;
                                        }
                                    }
                                    System.out.println(depExito ? "Depósito exitoso" : "Depósito fallido");
                                    break;

                                case 2:
                                    System.out.print("Número de cuenta: "); String nRet = sc.nextLine();
                                    System.out.print("Monto: "); double mRet = sc.nextDouble(); sc.nextLine();
                                    boolean retExito = false;
                                    for (Cuenta cu : cl.getCuentas()) {
                                        if ((cu.tipoCuenta().equals("Ahorro") || cu.tipoCuenta().equals("Débito") || cu.tipoCuenta().equals("Crédito"))
                                                && cu.getNumeroCuenta().equals(nRet)) {
                                            retExito = cu.retirar(mRet);
                                            break;
                                        }
                                    }
                                    System.out.println(retExito ? "Retiro exitoso" : "Retiro fallido");
                                    break;

                                case 3:
                                    System.out.print("Número de cuenta de crédito: "); String nCred = sc.nextLine();
                                    System.out.print("Monto: "); double mCred = sc.nextDouble(); sc.nextLine();
                                    boolean pagoExito = false;
                                    for (Cuenta cu : cl.getCuentas()) {
                                        if (cu.tipoCuenta().equals("Crédito") && cu.getNumeroCuenta().equals(nCred)) {
                                            pagoExito = cu.pagar(mCred);
                                            break;
                                        }
                                    }
                                    System.out.println(pagoExito ? "Pago/abono exitoso" : "Pago/abono fallido");
                                    break;

                                case 4:
                                    for (Cuenta cu : cl.getCuentas()) {
                                        if (cu.tipoCuenta().equals("Ahorro")) ((CuentaAhorro) cu).generarInteres();
                                        if (cu.tipoCuenta().equals("Débito")) ((CuentaDebito) cu).generarInteres();
                                    }
                                    System.out.println("Intereses generados.");
                                    break;

                                case 5:
                                    System.out.println("Saldo consolidado: " + cl.saldoConsolidado());
                                    break;

                                case 6:
                                    for (Cuenta cu : cl.getCuentas()) System.out.println(cu);
                                    break;

                                case 7:
                                    salirCli = true;
                                    break;

                                default:
                                    System.out.println("Opción inválida.");
                            }
                        }
                        break;
                    }
                }
                if (!clienteValido) System.out.println("Usuario o contraseña incorrectos.");
            }
        }
     
    }
}
