package banco.dl;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBTest {

    public static void main(String[] args) {
        try {
            System.out.println("Intentando conectar a MySQL...");

            Connection conn = Connector.getConnection();

            if (conn != null) {
                System.out.println("✔ Conexión exitosa a MySQL.");

                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery("SHOW TABLES");

                System.out.println("\nTablas encontradas en la base de datos:");
                while (rs.next()) {
                    System.out.println(" - " + rs.getString(1));
                }

                conn.close();
                System.out.println("\n✔ Prueba completada correctamente.");
            }

        } catch (Exception e) {
            System.out.println(" Error conectando a MySQL: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
