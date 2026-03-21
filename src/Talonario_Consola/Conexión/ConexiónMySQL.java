package Talonario_Consola.Conexión;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexiónMySQL {
	private final String user = "root";            
    private final String password = "1234";         
    private final String url = "jdbc:mysql://localhost:3306/Proyecto";
    private final String driver = "com.mysql.cj.jdbc.Driver";
    private Connection con = null;

    public Connection getConexion() throws SQLException {
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(this.url, this.user, this.password);

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println(e);
        }
        return con;
    }

    public void close() {
        try {
            con.close();
        } catch (SQLException e) {
            System.out.println("Conexión cerrada");
            e.printStackTrace();
        }
    }
}
